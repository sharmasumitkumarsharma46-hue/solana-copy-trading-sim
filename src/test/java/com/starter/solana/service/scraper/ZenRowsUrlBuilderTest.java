package com.starter.solana.service.scraper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ZenRowsUrlBuilderTest {

    @Test
    void buildUrl() {
        String js = "[" +
                "{\"click\": \".selector\"}" +
                "]";


        String url = new ZenRowsUrlBuilder()
                .withTarget("https://gmgn.ai/?chain=sol&tab=trending")
                .withJsRender(true)
                .withJsInstructions("[{\"click\":\".selector\"}]")
                .withPremiumProxies(true)
                .build();

        String expectedUrl = "https://api.zenrows.com/v1/?apikey=ec26d39fca00c36e348413bcc91b19df1ec8b0b6&url=https%3A%2F%2Fgmgn.ai%2F%3Fchain%3Dsol%26tab%3Dtrending&js_render=true&js_instructions=%255B%257B%2522click%2522%253A%2522.selector%2522%257D%255D&premium_proxy=true";

        assertEquals(expectedUrl, url);
    }

}