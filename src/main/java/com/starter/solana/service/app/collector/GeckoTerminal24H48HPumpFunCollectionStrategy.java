package com.starter.solana.service.app.collector;

import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.geckotermial.PoolDataFilterCriteria;
import com.starter.solana.service.scraperV2.geckotermial.dto.PoolData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.IntStream;

@Component
@Slf4j
@RequiredArgsConstructor
public class GeckoTerminal24H48HPumpFunCollectionStrategy implements TokenCollectionStrategy {
    private final ScrapingFacade<PoolData, PoolDataFilterCriteria> trendingTokensFacade;

    private static final String GECKO_TERMINAL_URL_TEMPLATE = "https://app.geckoterminal.com/api/p1/pools?include=dex%%2Cdex.network%%2Ctokens&page=%d&include_network_metrics=true&include_meta=1&pool_creation_hours_ago%%5Bgte%%5D=24&pool_creation_hours_ago%%5Blte%%5D=48&sort=-24h_transactions&networks=solana&dexes=raydium%%2Craydium-clmm";
    private static final int MAX_PAGES = 15;

    @Value("${solscan.token.sol}")
    private String sol;

    @Value("${solscan.token.wsol}")
    private String wsol;

    @Override
    public DataSource getSource() {
        return DataSource.GECKO_TERMINAL_24_48H_PUMP_FUN;
    }

    @Override
    public List<String> collect() {
        log.info("Collecting tokens from gecko terminal");
        return IntStream.range(1, MAX_PAGES)
                .mapToObj(this::collectFromPage)
                .flatMap(List::stream)
                .distinct()
                .toList();
    }

    private List<String> collectFromPage(int pageNumber) {
        String url = String.format(GECKO_TERMINAL_URL_TEMPLATE, pageNumber);
        return trendingTokensFacade.scrapeData(url, PoolDataFilterCriteria.builder().build())
                .stream()
                .map(PoolData::getAddress)
                .filter(this::isValidToken)
                .toList();
    }

    private boolean isValidToken(String address) {
        return !address.equals(sol)
                && !address.equals(wsol)
                && address.endsWith("pump");
    }
}