package com.starter.solana.service.scraper.scraping;

import com.starter.solana.service.scraper.Constants;
import com.starter.solana.service.scraper.ScrapingFacade;
import com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinData;
import com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinFilterCriteria;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class PumpCoinScrapingTest {

    @Autowired
    ScrapingFacade<PumpCoinData, PumpCoinFilterCriteria> facade;

    @Test
    void scrape() {
        PumpCoinFilterCriteria build = PumpCoinFilterCriteria.builder().build();
        List<PumpCoinData> scrape = facade.scrapeData(Constants.PUMP_COIN_URL, build);
        System.out.println(scrape);
    }
}
