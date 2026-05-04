package com.starter.solana.service.scraper.gmgn;

import com.starter.solana.service.scraper.Constants;
import com.starter.solana.service.scraper.FilterCriteria;
import com.starter.solana.service.scraper.ScrapedData;
import com.starter.solana.service.scraper.ScrapingStrategy;
import com.starter.solana.service.selenium.ClickService;
import com.starter.solana.service.selenium.ScrollService;
import com.starter.solana.service.selenium.WebDriverManager;
import com.starter.solana.service.selenium.scroll.*;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Slf4j
public abstract class GmgnSeleniumScrapingStrategy<T extends ScrapedData, C extends FilterCriteria> implements ScrapingStrategy<T, C> {

    protected final ClickService clickService;
    protected final ScrollService scrollService;
    protected final List<ScrollStrategy> scrollStrategies;

    protected GmgnSeleniumScrapingStrategy(ClickService clickService, ScrollService scrollService) {
        this.clickService = clickService;
        this.scrollService = scrollService;
        this.scrollStrategies = Arrays.asList(
                new FastJsScrollStrategy(),
                new SlowJsScrollStrategy(),
                new RegularFastScrollStrategy(),
                new RegularSlowScrollStrategy()
        );
    }

    @Override
    public List<T> scrape(String url, C criteria) throws Exception {
        List<T> bestResult = new ArrayList<>();
        boolean allStrategiesFailed = true;

        for (ScrollStrategy scrollStrategy : scrollStrategies) {
            log.info("Scraping with strategy: {}", scrollStrategy.getClass().getSimpleName());

            WebDriver driver = null;
            try {
                driver = WebDriverManager.createWebDriver(true);
                List<T> scrapedData = fetchData(driver, url, scrollStrategy);
                List<T> filteredData = filterData(scrapedData, criteria);

                if (filteredData.size() > bestResult.size()) {
                    bestResult = filteredData;
                    allStrategiesFailed = false;
                }
            } catch (Exception e) {
                log.warn("Error for strategy {} fetching data: {}",
                        scrollStrategy.getClass().getSimpleName(), e.getMessage());
            } finally {
                if (driver != null) driver.quit();
                Thread.sleep(10000);
            }
        }

        if (allStrategiesFailed) {
            throw new RuntimeException("All Selenium scraping strategies failed.");
        }

        return bestResult;
    }

    protected List<String> collectPageSources(WebDriver driver, ScrollStrategy strategy)
            throws InterruptedException {
        List<String> pageSources = new ArrayList<>();

        strategy.initialScroll(driver, scrollService);
        Thread.sleep(strategy.getWaitTime());
        strategy.scrollBack(driver, scrollService);

        for (int i = 0; i < Constants.SCROLL_COUNT; i++) {
            pageSources.add(driver.getPageSource());
            strategy.scroll(driver, scrollService);
            Thread.sleep(strategy.getWaitTime());
        }
        pageSources.add(driver.getPageSource());
        return pageSources;
    }

    protected abstract List<T> fetchData(WebDriver driver, String url, ScrollStrategy strategy) throws InterruptedException;
    protected abstract List<T> filterData(List<T> data, C criteria);
}
