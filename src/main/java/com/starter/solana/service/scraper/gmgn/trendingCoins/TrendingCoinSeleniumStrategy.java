package com.starter.solana.service.scraper.gmgn.trendingCoins;

import com.starter.solana.service.scraper.gmgn.GmgnSeleniumScrapingStrategy;
import com.starter.solana.service.selenium.scroll.ScrollStrategy;
import com.starter.solana.service.selenium.ClickService;
import com.starter.solana.service.selenium.ScrollService;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;


public class TrendingCoinSeleniumStrategy extends GmgnSeleniumScrapingStrategy<TrendingCoinsData, TrendingCoinsFilterCriteria> {

    public TrendingCoinSeleniumStrategy(ClickService clickService, ScrollService scrollService) {
        super(clickService, scrollService);
    }

    @Override
    protected List<TrendingCoinsData> fetchData(WebDriver driver, String url, ScrollStrategy strategy)
            throws InterruptedException {
        driver.get(url);
        Thread.sleep(500);
        clickService.clickOnClosePopupSelector(driver);

        List<String> pageSources = collectPageSources(driver, strategy);
        return processPageSources(pageSources);
    }

    @Override
    protected List<TrendingCoinsData> filterData(List<TrendingCoinsData> data, TrendingCoinsFilterCriteria criteria) {
        return TrendingCoinsFilter.filterData(data, criteria);
    }

    private List<TrendingCoinsData> processPageSources(List<String> pageSources) {
        return pageSources.stream()
                .flatMap(source -> TrendingCoinsFetcher.fetchTrendingCoinsData(source).stream())
                .collect(Collectors.toList());
    }


}

