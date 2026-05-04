package com.starter.solana.service.scraper.gmgn.trendingCoins;

import com.starter.solana.service.scraper.FilterData;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
public class TrendingCoinsFilter implements FilterData {

    public static List<TrendingCoinsData> filterData(List<TrendingCoinsData> dataList, TrendingCoinsFilterCriteria filterCriteria) {
        List<Predicate<TrendingCoinsData>> predicates = new ArrayList<>();

        if (filterCriteria instanceof TrendingCoinsFilterCriteria trendingCoinsFilterCriteria) {
            if (trendingCoinsFilterCriteria.getMinAgeInMinutes() != null) {
                predicates.add(data -> data.getAgeInMinutes() >= trendingCoinsFilterCriteria.getMinAgeInMinutes());
            }
            if (trendingCoinsFilterCriteria.getMaxAgeInMinutes() != null) {
                predicates.add(data -> data.getAgeInMinutes() <= trendingCoinsFilterCriteria.getMaxAgeInMinutes());
            }
            if (trendingCoinsFilterCriteria.getMinLiquidity() != null) {
                predicates.add(data -> data.getLiquidity() >= trendingCoinsFilterCriteria.getMinLiquidity());
            }
            if (trendingCoinsFilterCriteria.getMaxLiquidity() != null) {
                predicates.add(data -> data.getLiquidity() <= trendingCoinsFilterCriteria.getMaxLiquidity());
            }
            if (trendingCoinsFilterCriteria.getMinMcap() != null) {
                predicates.add(data -> data.getMcap() >= trendingCoinsFilterCriteria.getMinMcap());
            }
            if (trendingCoinsFilterCriteria.getMaxMcap() != null) {
                predicates.add(data -> data.getMcap() <= trendingCoinsFilterCriteria.getMaxMcap());
            }
            if (trendingCoinsFilterCriteria.getMinHolders() != null) {
                predicates.add(data -> data.getHolders() >= trendingCoinsFilterCriteria.getMinHolders());
            }
            if (trendingCoinsFilterCriteria.getMaxHolders() != null) {
                predicates.add(data -> data.getHolders() <= trendingCoinsFilterCriteria.getMaxHolders());
            }
            if (trendingCoinsFilterCriteria.getMinTransactions() != null) {
                predicates.add(data -> data.getTransactions() >= trendingCoinsFilterCriteria.getMinTransactions());
            }
            if (trendingCoinsFilterCriteria.getMaxTransactions() != null) {
                predicates.add(data -> data.getTransactions() <= trendingCoinsFilterCriteria.getMaxTransactions());
            }
            if (trendingCoinsFilterCriteria.getMinBuyTransactions() != null) {
                predicates.add(data -> data.getBuyTransactions() >= trendingCoinsFilterCriteria.getMinBuyTransactions());
            }
            if (trendingCoinsFilterCriteria.getMaxBuyTransactions() != null) {
                predicates.add(data -> data.getBuyTransactions() <= trendingCoinsFilterCriteria.getMaxBuyTransactions());
            }
            if (trendingCoinsFilterCriteria.getMinSellTransactions() != null) {
                predicates.add(data -> data.getSellTransactions() >= trendingCoinsFilterCriteria.getMinSellTransactions());
            }
            if (trendingCoinsFilterCriteria.getMaxSellTransactions() != null) {
                predicates.add(data -> data.getSellTransactions() <= trendingCoinsFilterCriteria.getMaxSellTransactions());
            }
            if (trendingCoinsFilterCriteria.getMinVolume() != null) {
                predicates.add(data -> data.getVolume() >= trendingCoinsFilterCriteria.getMinVolume());
            }
            if (trendingCoinsFilterCriteria.getMaxVolume() != null) {
                predicates.add(data -> data.getVolume() <= trendingCoinsFilterCriteria.getMaxVolume());
            }
            if (trendingCoinsFilterCriteria.getMinPrice() != null) {
                predicates.add(data -> data.getPrice() >= trendingCoinsFilterCriteria.getMinPrice());
            }
            if (trendingCoinsFilterCriteria.getMaxPrice() != null) {
                predicates.add(data -> data.getPrice() <= trendingCoinsFilterCriteria.getMaxPrice());
            }
            if (trendingCoinsFilterCriteria.getNoMint() != null) {
                predicates.add(data -> data.isNoMint() == trendingCoinsFilterCriteria.getNoMint());
            }
            if (trendingCoinsFilterCriteria.getBlacklist() != null) {
                predicates.add(data -> data.isBlacklist() == trendingCoinsFilterCriteria.getBlacklist());
            }
            if (trendingCoinsFilterCriteria.getBurnt() != null) {
                predicates.add(data -> data.isBurnt() == trendingCoinsFilterCriteria.getBurnt());
            }
            if (trendingCoinsFilterCriteria.getMinTop10() != null) {
                predicates.add(data -> data.getTop10() >= trendingCoinsFilterCriteria.getMinTop10());
            }
            if (trendingCoinsFilterCriteria.getMaxTop10() != null) {
                predicates.add(data -> data.getTop10() <= trendingCoinsFilterCriteria.getMaxTop10());
            }
            if (trendingCoinsFilterCriteria.getMinInsiders() != null) {
                predicates.add(data -> data.getInsiders() >= trendingCoinsFilterCriteria.getMinInsiders());
            }
            if (trendingCoinsFilterCriteria.getMaxInsiders() != null) {
                predicates.add(data -> data.getInsiders() <= trendingCoinsFilterCriteria.getMaxInsiders());
            }
        }

        List<TrendingCoinsData> filter = FilterData.filter(dataList, predicates);

        log.info("Filtered down to {} trending coins from initial {} records", filter.size(), dataList.size());

        return filter;
    }

}