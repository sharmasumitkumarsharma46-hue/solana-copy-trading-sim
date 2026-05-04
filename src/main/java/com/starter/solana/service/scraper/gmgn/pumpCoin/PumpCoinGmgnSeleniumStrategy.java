package com.starter.solana.service.scraper.gmgn.pumpCoin;

import com.starter.solana.service.scraper.gmgn.GmgnSeleniumScrapingStrategy;
import com.starter.solana.service.selenium.ClickService;
import com.starter.solana.service.selenium.ScrollService;
import com.starter.solana.service.selenium.scroll.ScrollStrategy;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;


public class PumpCoinGmgnSeleniumStrategy extends GmgnSeleniumScrapingStrategy<PumpCoinData, PumpCoinFilterCriteria> {

    public PumpCoinGmgnSeleniumStrategy(ClickService clickService, ScrollService scrollService) {
        super(clickService, scrollService);
    }

    @Override
    protected List<PumpCoinData> fetchData(WebDriver driver, String url, ScrollStrategy strategy)
            throws InterruptedException {
        driver.get(url);
        Thread.sleep(500);
        clickService.clickOnClosePopupSelector(driver);

        List<String> pageSources = collectPageSources(driver, strategy);
        return processPageSources(pageSources);
    }

    @Override
    protected List<PumpCoinData> filterData(List<PumpCoinData> data, PumpCoinFilterCriteria criteria) {
        return PumpCoinFilter.filterData(data, criteria);
    }

    private List<PumpCoinData> processPageSources(List<String> pageSources) {
        return pageSources.stream()
                .flatMap(source -> PumpCoinFetcher.fetchPumpCoinsData(source).stream())
                .collect(Collectors.toList());
    }

}

