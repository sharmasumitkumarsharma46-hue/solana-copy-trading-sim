package com.starter.solana.service.scraper.gmgn.trendingCoins;

import com.starter.solana.service.scraper.gmgn.GmgnZenrowsScrapingStrategy;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;

import java.util.ArrayList;
import java.util.List;

public class TrendingCoinZenrowsStrategy extends GmgnZenrowsScrapingStrategy<TrendingCoinsData, TrendingCoinsFilterCriteria> {
    public TrendingCoinZenrowsStrategy(ProxyStrategy proxyStrategy) {
        super(proxyStrategy);
    }

    @Override
    protected List<TrendingCoinsData> processPageSources(List<String> pageSources) {
        List<TrendingCoinsData> trendingCoinsData = new ArrayList<>();
        for (String source : pageSources) {
            trendingCoinsData.addAll(TrendingCoinsFetcher.fetchTrendingCoinsData(source));
        }
        return trendingCoinsData;
    }

    @Override
    protected List<TrendingCoinsData> filterData(List<TrendingCoinsData> data, TrendingCoinsFilterCriteria criteria) {
        return TrendingCoinsFilter.filterData(data, criteria);
    }
}