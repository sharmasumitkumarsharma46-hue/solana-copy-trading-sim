package com.starter.solana.service.scraper.gmgn.topTraders;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static com.starter.solana.service.scraper.gmgn.topTraders.TopTradersDataParser.*;

@Slf4j
public class TopTradersFilter {
    public static List<TopTradersData> filterData(List<TopTradersData> dataList, TopTradersFilterCriteria filterCriteria) {
        List<Predicate<TopTradersData>> predicates = new ArrayList<>();

        if (filterCriteria.getMinBalance() != null) {
            predicates.add(data -> parseDouble(data.getBalance()) >= filterCriteria.getMinBalance());
        }
        if (filterCriteria.getMaxBalance() != null) {
            predicates.add(data -> parseDouble(data.getBalance()) <= filterCriteria.getMaxBalance());
        }
        if (filterCriteria.getMinBought() != null) {
            predicates.add(data -> parseDoubleWithMultiplier(data.getBought()) >= filterCriteria.getMinBought());
        }
        if (filterCriteria.getMaxBought() != null) {
            predicates.add(data -> parseDoubleWithMultiplier(data.getBought()) <= filterCriteria.getMaxBought());
        }
        if (filterCriteria.getMinSold() != null) {
            predicates.add(data -> parseDoubleWithMultiplier(data.getSold()) >= filterCriteria.getMinSold());
        }
        if (filterCriteria.getMaxSold() != null) {
            predicates.add(data -> parseDoubleWithMultiplier(data.getSold()) <= filterCriteria.getMaxSold());
        }
        if (filterCriteria.getMinPnl() != null) {
            predicates.add(data -> parseDouble(data.getPnl()) >= filterCriteria.getMinPnl());
        }
        if (filterCriteria.getMaxPnl() != null) {
            predicates.add(data -> parseDouble(data.getPnl()) <= filterCriteria.getMaxPnl());
        }
        if (filterCriteria.getMinPnlPercent() != null) {
            predicates.add(data -> parseDouble(data.getPnlPercent()) >= filterCriteria.getMinPnlPercent());
        }
        if (filterCriteria.getMaxPnlPercent() != null) {
            predicates.add(data -> parseDouble(data.getPnlPercent()) <= filterCriteria.getMaxPnlPercent());
        }
        if (filterCriteria.getMinRealized() != null) {
            predicates.add(data -> parseDouble(data.getRealized()) >= filterCriteria.getMinRealized());
        }
        if (filterCriteria.getMaxRealized() != null) {
            predicates.add(data -> parseDouble(data.getRealized()) <= filterCriteria.getMaxRealized());
        }
        if (filterCriteria.getMinRealizedPercent() != null) {
            predicates.add(data -> parseDouble(data.getRealizedPercent()) >= filterCriteria.getMinRealizedPercent());
        }
        if (filterCriteria.getMaxRealizedPercent() != null) {
            predicates.add(data -> parseDouble(data.getRealizedPercent()) <= filterCriteria.getMaxRealizedPercent());
        }
        if (filterCriteria.getMinUnrealized() != null) {
            predicates.add(data -> parseDouble(data.getUnrealized()) >= filterCriteria.getMinUnrealized());
        }
        if (filterCriteria.getMaxUnrealized() != null) {
            predicates.add(data -> parseDouble(data.getUnrealized()) <= filterCriteria.getMaxUnrealized());
        }
        if (filterCriteria.getMinAverageCost() != null) {
            predicates.add(data -> parseDouble(data.getAverageCost()) >= filterCriteria.getMinAverageCost());
        }
        if (filterCriteria.getMaxAverageCost() != null) {
            predicates.add(data -> parseDouble(data.getAverageCost()) <= filterCriteria.getMaxAverageCost());
        }
        if (filterCriteria.getMinAverageSold() != null) {
            predicates.add(data -> parseDouble(data.getAverageSold()) >= filterCriteria.getMinAverageSold());
        }
        if (filterCriteria.getMaxAverageSold() != null) {
            predicates.add(data -> parseDouble(data.getAverageSold()) <= filterCriteria.getMaxAverageSold());
        }
        if (filterCriteria.getMinBoughtTxnCount() != null) {
            predicates.add(data -> parseInt(data.getBoughtTxnCount()) >= filterCriteria.getMinBoughtTxnCount());
        }
        if (filterCriteria.getMaxBoughtTxnCount() != null) {
            predicates.add(data -> parseInt(data.getBoughtTxnCount()) <= filterCriteria.getMaxBoughtTxnCount());
        }
        if (filterCriteria.getMinSoldTxnCount() != null) {
            predicates.add(data -> parseInt(data.getSoldTxnCount()) >= filterCriteria.getMinSoldTxnCount());
        }
        if (filterCriteria.getMaxSoldTxnCount() != null) {
            predicates.add(data -> parseInt(data.getSoldTxnCount()) <= filterCriteria.getMaxSoldTxnCount());
        }
        if (filterCriteria.getMinTimeAgo() != null) {
            predicates.add(data -> parseTimeAgo(data.getTimeAgo()) >= filterCriteria.getMinTimeAgo());
        }
        if (filterCriteria.getMaxTimeAgo() != null) {
            predicates.add(data -> parseTimeAgo(data.getTimeAgo()) <= filterCriteria.getMaxTimeAgo());
        }

        List<TopTradersData> filter = filter(dataList, predicates);

        log.info("Filtered down to {} traders from initial {} records", filter.size(), dataList.size());

        return filter;
    }


    private static List<TopTradersData> filter(List<TopTradersData> dataList, List<Predicate<TopTradersData>> predicates) {
        return dataList.stream()
                .filter(predicates.stream().reduce(x -> true, Predicate::and))
                .toList();
    }
}