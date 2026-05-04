package com.starter.solana.service.scraperV2;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ScrapingFacade<T extends ScrapedData, F extends FilterCriteria> {
    private final List<ScrapingStrategy<T, F>> strategies;

    public ScrapingFacade(List<ScrapingStrategy<T, F>> strategies) {
        this.strategies = strategies;
    }

    public List<T> scrapeData(String url, F criteria) {
        for (ScrapingStrategy<T, F> strategy : strategies) {
            try {
                return strategy.scrape(url, criteria);
            } catch (Exception e) {
                log.warn("Strategy {} failed: {}", 
                    strategy.getClass().getSimpleName(), 
                    e.getMessage());
            }
        }
        log.error("All scraping strategies failed");
        return new ArrayList<>();
    }
}