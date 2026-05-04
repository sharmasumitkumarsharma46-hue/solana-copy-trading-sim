package com.starter.solana.service.scraper.gmgn.topTraders;

import com.starter.solana.service.scraper.ScrapingStrategy;
import com.starter.solana.service.scraper.ZenRowsUrlBuilder;
import com.starter.solana.service.scraper.proxy.ProxyHandler;
import com.starter.solana.service.scraper.proxy.ProxyHandlerFactory;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;
import org.apache.hc.client5.http.fluent.Request;

import java.io.IOException;
import java.util.List;

import static com.starter.solana.service.scraper.gmgn.topTraders.TopTradersFetcher.fetchTopTradersData;

public class TopTradersZenrowsStrategy implements ScrapingStrategy<TopTradersData, TopTradersFilterCriteria> {
    private final ProxyStrategy proxyStrategy;

    public TopTradersZenrowsStrategy(ProxyStrategy proxyStrategy) {
        this.proxyStrategy = proxyStrategy;
    }

    @Override
    public List<TopTradersData> scrape(String url, TopTradersFilterCriteria criteria) throws IOException {
        String html = takeSource(url);

        List<TopTradersData> topTradersData = fetchTopTradersData(html);
        return TopTradersFilter.filterData(topTradersData, criteria);
    }

    private String takeSource(String url) throws IOException {
        ProxyHandler proxyHandler = ProxyHandlerFactory.getHandler(proxyStrategy);

        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(true)
                .withJsInstructions(instructions());

        builder = proxyHandler.applyProxy(builder);
        String zenrowsEncodedUrl = builder.build();

        return Request.get(zenrowsEncodedUrl)
                .execute().returnContent().asString();
    }

    private String instructions() {
        String instructions = """
        [
            {"wait_for": ".button[aria-label='Close']"},
            {"click": ".button[aria-label='Close']"},
            {"wait": 500}
        ]
        """;

        return instructions.trim();
    }
}
