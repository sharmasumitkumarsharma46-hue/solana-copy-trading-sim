package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins;

import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PairData;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
public class PumpCoinDataFilter {
    public static List<PairData> filterData(List<PairData> dataList, PumpCoinDataFilterCriteria criteria) {
        List<Predicate<PairData>> predicates = new ArrayList<>();

        if (criteria.getMinQuoteReserve() != null) {
            predicates.add(data -> Double.parseDouble(data.getQuoteReserve()) >= criteria.getMinQuoteReserve());
        }
        if (criteria.getMaxQuoteReserve() != null) {
            predicates.add(data -> Double.parseDouble(data.getQuoteReserve()) <= criteria.getMaxQuoteReserve());
        }
        
        if (criteria.getMinInitialLiquidity() != null) {
            predicates.add(data -> Double.parseDouble(data.getInitialLiquidity()) >= criteria.getMinInitialLiquidity());
        }
        if (criteria.getMaxInitialLiquidity() != null) {
            predicates.add(data -> Double.parseDouble(data.getInitialLiquidity()) <= criteria.getMaxInitialLiquidity());
        }
        
        if (criteria.getMinOpenTimestamp() != null) {
            predicates.add(data -> data.getOpenTimestamp() >= criteria.getMinOpenTimestamp());
        }
        if (criteria.getMaxOpenTimestamp() != null) {
            predicates.add(data -> data.getOpenTimestamp() <= criteria.getMaxOpenTimestamp());
        }

        // BaseTokenInfo filters
        if (criteria.getMinPrice() != null) {
            predicates.add(data -> Double.parseDouble(data.getBaseTokenInfo().getPrice()) >= criteria.getMinPrice());
        }
        if (criteria.getMaxPrice() != null) {
            predicates.add(data -> Double.parseDouble(data.getBaseTokenInfo().getPrice()) <= criteria.getMaxPrice());
        }
        
        if (criteria.getMinHolderCount() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getHolderCount() >= criteria.getMinHolderCount());
        }
        if (criteria.getMaxHolderCount() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getHolderCount() <= criteria.getMaxHolderCount());
        }
        
        if (criteria.getMinVolume() != null) {
            predicates.add(data -> Double.parseDouble(data.getBaseTokenInfo().getVolume()) >= criteria.getMinVolume());
        }
        if (criteria.getMaxVolume() != null) {
            predicates.add(data -> Double.parseDouble(data.getBaseTokenInfo().getVolume()) <= criteria.getMaxVolume());
        }
        
        if (criteria.getMinSwaps() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getSwaps() >= criteria.getMinSwaps());
        }
        if (criteria.getMaxSwaps() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getSwaps() <= criteria.getMaxSwaps());
        }
        
        if (criteria.getMinBuys() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getBuys() >= criteria.getMinBuys());
        }
        if (criteria.getMaxBuys() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getBuys() <= criteria.getMaxBuys());
        }
        
        if (criteria.getMinSells() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getSells() >= criteria.getMinSells());
        }
        if (criteria.getMaxSells() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getSells() <= criteria.getMaxSells());
        }
        
        // Status filters
        if (criteria.getLaunchpadStatus() != null) {
            predicates.add(data -> data.getBaseTokenInfo().getLaunchpadStatus().equals(criteria.getLaunchpadStatus()));
        }
        
        // Social media presence filters
        if (Boolean.TRUE.equals(criteria.getHasTwitter())) {
            predicates.add(data -> data.getBaseTokenInfo().getSocialLinks().getTwitterUsername() != null);
        }
        if (Boolean.TRUE.equals(criteria.getHasWebsite())) {
            predicates.add(data -> data.getBaseTokenInfo().getSocialLinks().getWebsite() != null);
        }
        if (Boolean.TRUE.equals(criteria.getHasTelegram())) {
            predicates.add(data -> data.getBaseTokenInfo().getSocialLinks().getTelegram() != null);
        }

        List<PairData> filtered = filter(dataList, predicates);
        
        log.info("Filtered down to {} pairs from initial {} records", filtered.size(), dataList.size());
        
        return filtered;
    }

    private static List<PairData> filter(List<PairData> dataList, List<Predicate<PairData>> predicates) {
        return dataList.stream()
                .filter(predicates.stream().reduce(x -> true, Predicate::and))
                .toList();
    }
}