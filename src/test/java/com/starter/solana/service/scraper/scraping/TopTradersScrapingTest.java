package com.starter.solana.service.scraper.scraping;

import com.starter.solana.service.scraper.Constants;
import com.starter.solana.service.scraper.gmgn.topTraders.TopTradersData;
import com.starter.solana.service.scraper.gmgn.topTraders.TopTradersFilterCriteria;
import com.starter.solana.service.scraper.ScrapingFacade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.List;


@SpringBootTest
class TopTradersScrapingTest {

    @Autowired
    ScrapingFacade<TopTradersData, TopTradersFilterCriteria> facade;

    @Test
    void scrape() throws IOException {
        String tokenAddress = "F9mWjEo9y7KqreRTb1pUL7UZHQXLfoUJpy431jx9imR3";

        TopTradersFilterCriteria build = TopTradersFilterCriteria.builder()
                .build();

        List<TopTradersData> scrape = facade.scrapeData(Constants.TOP_TRADERS_URL_TEMPLATE.replace("{tokenAddress}", tokenAddress), build);

        System.out.println(scrape);

    }
}