package com.starter.solana.service.scraper.gmgn.topTraders;

import com.starter.solana.service.scraper.ScrapingStrategy;
import com.starter.solana.service.selenium.ClickService;
import com.starter.solana.service.selenium.WebDriverManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;

import java.util.List;

@Slf4j
public class TopTradersSeleniumStrategy implements ScrapingStrategy<TopTradersData, TopTradersFilterCriteria> {
    private final ClickService clickService;

    public TopTradersSeleniumStrategy(ClickService clickService) {
        this.clickService = clickService;
    }

    @Override
    public List<TopTradersData> scrape(String url, TopTradersFilterCriteria criteria) {
        WebDriver driver = null;
        try {
            driver = WebDriverManager.createWebDriver(true);
            List<TopTradersData> topTradersData = fetchTopTradersData(driver, url);
            List<TopTradersData> filteredTrades = TopTradersFilter.filterData(topTradersData, criteria);

            log.info("Fetched after filters {} top traders", filteredTrades.size());
            return filteredTrades;
        } catch (Exception e) {
            throw new RuntimeException("Error fetching top traders data", e);
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private List<TopTradersData> fetchTopTradersData(WebDriver driver, String url) throws InterruptedException {
        driver.get(url);
        clickService.clickOnClosePopupSelector(driver);
        Thread.sleep(500);
        return TopTradersFetcher.fetchTopTradersData(driver.getPageSource());
    }
}
