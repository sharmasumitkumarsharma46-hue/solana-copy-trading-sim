package com.starter.solana.service.scraper.geckoterminal;

import org.junit.jupiter.api.Test;

class GeckoTerminalUrlBuilderTest {

    @Test
    public void build(){
        String url = GeckoTerminalUrlBuilder.builder()
                .withLiquidity(1, 200)
                .withPage(1)
                .build();

        System.out.println(url);
        System.out.println("wait");

    }

}