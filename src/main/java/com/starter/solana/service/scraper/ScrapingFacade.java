package com.starter.solana.service.scraper;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ScrapingFacade<T extends ScrapedData, C extends FilterCriteria> {
    private final List<ScrapingStrategy<T, C>> strategies;

    public ScrapingFacade(List<ScrapingStrategy<T, C>> strategies) {
        this.strategies = strategies;
    }

    public List<T> scrapeData(String url, C criteria) {
        for (ScrapingStrategy<T, C> strategy : strategies) {
            try {
                return strategy.scrape(url, criteria);
            }
            catch (Exception e) {
                log.warn("Strategy {} failed: {}",
                        strategy.getClass().getSimpleName(), e.getMessage());
            }
        }
        log.error("All scraping strategies failed");
        return new ArrayList<>();
    }
}
