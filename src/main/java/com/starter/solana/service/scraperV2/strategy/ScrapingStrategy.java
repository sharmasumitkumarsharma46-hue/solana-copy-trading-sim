package com.starter.solana.service.scraperV2.strategy;

import java.util.List;

public interface ScrapingStrategy<T extends ScrapedData, C extends FilterCriteria> {
    List<T> scrape(String url, C criteria);
}