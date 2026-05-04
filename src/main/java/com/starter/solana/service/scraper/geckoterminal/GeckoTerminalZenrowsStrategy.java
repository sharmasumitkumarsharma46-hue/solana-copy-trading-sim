package com.starter.solana.service.scraper.geckoterminal;

import com.starter.solana.service.scraper.ScrapingStrategy;
import com.starter.solana.service.scraper.ZenRowsUrlBuilder;
import com.starter.solana.service.scraper.proxy.ProxyHandler;
import com.starter.solana.service.scraper.proxy.ProxyHandlerFactory;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;
import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.response.TokenMarketInfoResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.fluent.Request;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Slf4j
public class GeckoTerminalZenrowsStrategy implements ScrapingStrategy<GeckoTerminalData, GeckoTerminalFilterCriteria> {
    private final ProxyStrategy proxyStrategy;
    private final SolscanService solscanService;

    public GeckoTerminalZenrowsStrategy(ProxyStrategy proxyStrategy, SolscanService solscanService) {
        this.proxyStrategy = proxyStrategy;
        this.solscanService = solscanService;
    }

    @Override
    public List<GeckoTerminalData> scrape(String url, GeckoTerminalFilterCriteria criteria) throws Exception {
        List<String> htmlPageSources = collectPageSources(url);
        List<GeckoTerminalData> geckoTerminalData = processPageSources(htmlPageSources);

        return geckoTerminalData.stream()
                .filter(deleteDuplicates(GeckoTerminalData::getPoolAddress))
                .peek(geckoTerminalToken -> {
                    try {
                        TokenMarketInfoResponse tokenMarketInfo = solscanService.getTokenMarketInfo(geckoTerminalToken.getPoolAddress());
                        String tokenAddress = findTokenAddress(tokenMarketInfo, geckoTerminalToken.getPoolAddress());
                        geckoTerminalToken.setAddress(tokenAddress);
                    }
                    catch (Exception e) {
                        log.error("Error processing token market info for pool address: {}", geckoTerminalToken.getPoolAddress(), e);
                        geckoTerminalToken.setAddress(null);
                    }
                })
                .filter(token -> Objects.nonNull(token.getAddress()))
                .collect(Collectors.toList());
    }

    private static <T> Predicate<T> deleteDuplicates(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    private String findTokenAddress(TokenMarketInfoResponse tokenMarketInfo, String poolAddress) {
        if (tokenMarketInfo == null || tokenMarketInfo.getData() == null) {
            log.warn("Token market info or data is null for pool address: {}", poolAddress);
            return null;
        }

        String token1 = tokenMarketInfo.getData().getToken1();
        String token2 = tokenMarketInfo.getData().getToken2();
        String sol = solscanService.getSol();
        String wsol = solscanService.getWsol();

        if (token1.equalsIgnoreCase(sol) || token1.equalsIgnoreCase(wsol)) {
            return token2;
        } else if (token2.equalsIgnoreCase(sol) || token2.equalsIgnoreCase(wsol)) {
            return token1;
        } else {
            log.warn("No SOL account found in liquidity pool: {}", poolAddress);
            return null;
        }
    }

    public List<String> collectPageSources(String url) throws IOException {
        int pixelsToScroll = 1000;
        List<String> pageSources = new ArrayList<>();
        ProxyHandler proxyHandler = ProxyHandlerFactory.getHandler(proxyStrategy);

        log.info("Starting collection of page sources {}", proxyStrategy.name());

        for (int i = 1; i <= 3; i++) {
            ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                    .withTarget(url)
                    .withJsRender(true)
                    .withJsInstructions(instructions(pixelsToScroll * i));

            builder = proxyHandler.applyProxy(builder);
            String zenrowsEncodedUrl = builder.build();

            String pageSource = Request.get(zenrowsEncodedUrl)
                    .execute().returnContent().asString();

            pageSources.add(pageSource);
            log.info("Page source collected for page {} / 3", i);
        }

        return pageSources;
    }

    private String instructions(int scrollPosition) {
        String instructions = String.format("""
        [
            {"wait": 2000},
            {"evaluate": "window.scrollBy(0, %d)"},
            {"wait": 2000}
        ]
        """, scrollPosition);

        return instructions.trim();
    }

    protected List<GeckoTerminalData> processPageSources(List<String> pageSources) {
        List<GeckoTerminalData> allPumpCoinsData = new ArrayList<>();
        for (String source : pageSources) {
            allPumpCoinsData.addAll(GeckoTerminalFetcher.fetchTokenData(source));
        }
        return allPumpCoinsData;
    }
}