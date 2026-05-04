package com.starter.solana.service.scraper.scraping;

import com.starter.solana.service.scraper.ScrapingFacade;
import com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinsData;
import com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinsFilterCriteria;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class TrendingCoinScrapingTest {

    @Autowired
    ScrapingFacade<TrendingCoinsData, TrendingCoinsFilterCriteria> trendingCoinsFacade;

    @Test
    void fetchDataTrendingCoins() throws Exception {
        TrendingCoinsFilterCriteria build = TrendingCoinsFilterCriteria.builder().build();
        List<TrendingCoinsData> trendingCoinsData = trendingCoinsFacade.scrapeData("Constants.TRENDING_COINS_URL", build);
        trendingCoinsData.getFirst();
    }

}