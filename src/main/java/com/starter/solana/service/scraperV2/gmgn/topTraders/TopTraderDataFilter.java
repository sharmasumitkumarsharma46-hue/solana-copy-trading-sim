package com.starter.solana.service.scraperV2.gmgn.topTraders;

import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderData;
import lombok.extern.slf4j.Slf4j;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
public class TopTraderDataFilter {
    public static List<TopTraderData> filterData(List<TopTraderData> dataList, TopTraderDataFilterCriteria filterCriteria) {
        List<Predicate<TopTraderData>> predicates = new ArrayList<>();

        if (filterCriteria.getMinAmountCur() != null) {
            predicates.add(data -> data.getAmountCur() >= filterCriteria.getMinAmountCur());
        }
        if (filterCriteria.getMaxAmountCur() != null) {
            predicates.add(data -> data.getAmountCur() <= filterCriteria.getMaxAmountCur());
        }
        
        if (filterCriteria.getMinUsdValue() != null) {
            predicates.add(data -> data.getUsdValue() >= filterCriteria.getMinUsdValue());
        }
        if (filterCriteria.getMaxUsdValue() != null) {
            predicates.add(data -> data.getUsdValue() <= filterCriteria.getMaxUsdValue());
        }
        
        if (filterCriteria.getMinCostCur() != null) {
            predicates.add(data -> data.getCostCur() >= filterCriteria.getMinCostCur());
        }
        if (filterCriteria.getMaxCostCur() != null) {
            predicates.add(data -> data.getCostCur() <= filterCriteria.getMaxCostCur());
        }
        
        if (filterCriteria.getMinSellAmountCur() != null) {
            predicates.add(data -> data.getSellAmountCur() >= filterCriteria.getMinSellAmountCur());
        }
        if (filterCriteria.getMaxSellAmountCur() != null) {
            predicates.add(data -> data.getSellAmountCur() <= filterCriteria.getMaxSellAmountCur());
        }
        
        if (filterCriteria.getMinSellAmountPercentage() != null) {
            predicates.add(data -> data.getSellAmountPercentage() >= filterCriteria.getMinSellAmountPercentage());
        }
        if (filterCriteria.getMaxSellAmountPercentage() != null) {
            predicates.add(data -> data.getSellAmountPercentage() <= filterCriteria.getMaxSellAmountPercentage());
        }
        
        if (filterCriteria.getMinSellVolumeCur() != null) {
            predicates.add(data -> data.getSellVolumeCur() >= filterCriteria.getMinSellVolumeCur());
        }
        if (filterCriteria.getMaxSellVolumeCur() != null) {
            predicates.add(data -> data.getSellVolumeCur() <= filterCriteria.getMaxSellVolumeCur());
        }
        
        if (filterCriteria.getMinBuyVolumeCur() != null) {
            predicates.add(data -> data.getBuyVolumeCur() >= filterCriteria.getMinBuyVolumeCur());
        }
        if (filterCriteria.getMaxBuyVolumeCur() != null) {
            predicates.add(data -> data.getBuyVolumeCur() <= filterCriteria.getMaxBuyVolumeCur());
        }
        
        if (filterCriteria.getMinNetflowUsd() != null) {
            predicates.add(data -> data.getNetflowUsd() >= filterCriteria.getMinNetflowUsd());
        }
        if (filterCriteria.getMaxNetflowUsd() != null) {
            predicates.add(data -> data.getNetflowUsd() <= filterCriteria.getMaxNetflowUsd());
        }
        
        if (filterCriteria.getMinBuyTxCountCur() != null) {
            predicates.add(data -> data.getBuyTxCountCur() >= filterCriteria.getMinBuyTxCountCur());
        }
        if (filterCriteria.getMaxBuyTxCountCur() != null) {
            predicates.add(data -> data.getBuyTxCountCur() <= filterCriteria.getMaxBuyTxCountCur());
        }
        
        if (filterCriteria.getMinSellTxCountCur() != null) {
            predicates.add(data -> data.getSellTxCountCur() >= filterCriteria.getMinSellTxCountCur());
        }
        if (filterCriteria.getMaxSellTxCountCur() != null) {
            predicates.add(data -> data.getSellTxCountCur() <= filterCriteria.getMaxSellTxCountCur());
        }

        if (filterCriteria.getMinBalance() != null) {
            predicates.add(data -> new BigInteger(data.getBalance())
                    .compareTo(filterCriteria.getMinBalance()) >= 0);
        }
        if (filterCriteria.getMaxBalance() != null) {
            predicates.add(data -> new BigInteger(data.getBalance())
                    .compareTo(filterCriteria.getMaxBalance()) <= 0);
        }
        
        if (filterCriteria.getMinProfit() != null) {
            predicates.add(data -> data.getProfit() >= filterCriteria.getMinProfit());
        }
        if (filterCriteria.getMaxProfit() != null) {
            predicates.add(data -> data.getProfit() <= filterCriteria.getMaxProfit());
        }
        
        if (filterCriteria.getMinRealizedProfit() != null) {
            predicates.add(data -> data.getRealizedProfit() >= filterCriteria.getMinRealizedProfit());
        }
        if (filterCriteria.getMaxRealizedProfit() != null) {
            predicates.add(data -> data.getRealizedProfit() <= filterCriteria.getMaxRealizedProfit());
        }
        
        if (filterCriteria.getMinProfitChange() != null) {
            predicates.add(data -> data.getProfitChange() >= filterCriteria.getMinProfitChange());
        }
        if (filterCriteria.getMaxProfitChange() != null) {
            predicates.add(data -> data.getProfitChange() <= filterCriteria.getMaxProfitChange());
        }
        
        if (filterCriteria.getMinAvgCost() != null) {
            predicates.add(data -> data.getAvgCost() >= filterCriteria.getMinAvgCost());
        }
        if (filterCriteria.getMaxAvgCost() != null) {
            predicates.add(data -> data.getAvgCost() <= filterCriteria.getMaxAvgCost());
        }
        
        if (filterCriteria.getMinLastActiveTimestamp() != null) {
            predicates.add(data -> data.getLastActiveTimestamp() >= filterCriteria.getMinLastActiveTimestamp());
        }
        if (filterCriteria.getMaxLastActiveTimestamp() != null) {
            predicates.add(data -> data.getLastActiveTimestamp() <= filterCriteria.getMaxLastActiveTimestamp());
        }

        List<TopTraderData> filtered = filter(dataList, predicates);

        log.info("Filtered down to {} traders from initial {} records", filtered.size(), dataList.size());

        return filtered;
    }

    private static List<TopTraderData> filter(List<TopTraderData> dataList, List<Predicate<TopTraderData>> predicates) {
        return dataList.stream()
                .filter(predicates.stream().reduce(x -> true, Predicate::and))
                .toList();
    }
}