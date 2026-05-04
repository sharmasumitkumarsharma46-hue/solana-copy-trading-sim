package com.starter.solana.service.scraper.gmgn.pumpCoin;

import com.starter.solana.service.scraper.gmgn.GmgnZenrowsScrapingStrategy;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;

import java.util.ArrayList;
import java.util.List;


public class PumpCoinGmgnZenrowsStrategy extends GmgnZenrowsScrapingStrategy<PumpCoinData, PumpCoinFilterCriteria> {
    public PumpCoinGmgnZenrowsStrategy(ProxyStrategy proxyStrategy) {
        super(proxyStrategy);
    }

    @Override
    protected List<PumpCoinData> processPageSources(List<String> pageSources) {
        List<PumpCoinData> allPumpCoinsData = new ArrayList<>();
        for (String source : pageSources) {
            allPumpCoinsData.addAll(PumpCoinFetcher.fetchPumpCoinsData(source));
        }
        return allPumpCoinsData;
    }

    @Override
    protected List<PumpCoinData> filterData(List<PumpCoinData> data, PumpCoinFilterCriteria criteria) {
        return PumpCoinFilter.filterData(data, criteria);
    }
}