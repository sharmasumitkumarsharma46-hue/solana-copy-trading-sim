package com.starter.solana.service.scraper.gmgn.topTraders;

import com.starter.solana.service.scraper.ZenRowsUrlBuilder;
import com.starter.solana.service.scraper.proxy.ProxyHandler;
import com.starter.solana.service.scraper.proxy.ProxyHandlerFactory;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;
import org.apache.hc.client5.http.fluent.Request;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TopTradersFetcherTest {

    @Test
    public void test() throws IOException {
        String url = "https://gmgn.ai/sol/token/Fd3uiMB9eXgGFTxjwqTuMKuYmyqkNhNQv3ZXHnkmpump?tab=traders";

        ProxyStrategy proxyStrategy = ProxyStrategy.WITHOUT_PROXIES;

        ProxyHandler proxyHandler = ProxyHandlerFactory.getHandler(proxyStrategy);

        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(true)
                .withJsInstructions(instructions());

        builder = proxyHandler.applyProxy(builder);
        String zenrowsEncodedUrl = builder.build();

        String html = Request.get(zenrowsEncodedUrl)
                .execute().returnContent().asString();

        List<TopTradersData> topTradersData = TopTradersFetcher.fetchTopTradersData(html);
        System.out.println("elo");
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