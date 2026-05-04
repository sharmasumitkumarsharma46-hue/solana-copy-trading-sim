package com.starter.solana.service.scraper;

import java.util.List;

public interface ScrapingStrategy<T extends ScrapedData, C extends FilterCriteria> {
    List<T> scrape(String url, C criteria) throws Exception;
}