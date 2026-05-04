package com.starter.solana.service.analyzer.gmgn;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class SmartMoneyAnalysisFilter {
    public static boolean matchesCriteria(SmartMoneyAnalysis data, SmartMoneyAnalysisFilterCriteria filterCriteria) {
        List<Predicate<SmartMoneyAnalysis>> predicates = new ArrayList<>();

        if (filterCriteria.getMinPnl7d() != null) {
            predicates.add(d -> d.getPnl7d() >= filterCriteria.getMinPnl7d());
        }
        if (filterCriteria.getMaxPnl7d() != null) {
            predicates.add(d -> d.getPnl7d() <= filterCriteria.getMaxPnl7d());
        }
        if (filterCriteria.getMinRealizedProfit7d() != null) {
            predicates.add(d -> d.getRealizedProfit7d() >= filterCriteria.getMinRealizedProfit7d());
        }
        if (filterCriteria.getMaxRealizedProfit7d() != null) {
            predicates.add(d -> d.getRealizedProfit7d() <= filterCriteria.getMaxRealizedProfit7d());
        }
        if (filterCriteria.getMinWinrate7d() != null) {
            predicates.add(d -> d.getWinrate7d() >= filterCriteria.getMinWinrate7d());
        }
        if (filterCriteria.getMaxWinrate7d() != null) {
            predicates.add(d -> d.getWinrate7d() <= filterCriteria.getMaxWinrate7d());
        }
        if (filterCriteria.getMinUnrealizedProfits() != null) {
            predicates.add(d -> d.getUnrealizedProfits() >= filterCriteria.getMinUnrealizedProfits());
        }
        if (filterCriteria.getMaxUnrealizedProfits() != null) {
            predicates.add(d -> d.getUnrealizedProfits() <= filterCriteria.getMaxUnrealizedProfits());
        }
        if (filterCriteria.getMinTotalProfit() != null) {
            predicates.add(d -> d.getTotalProfit() >= filterCriteria.getMinTotalProfit());
        }
        if (filterCriteria.getMaxTotalProfit() != null) {
            predicates.add(d -> d.getTotalProfit() <= filterCriteria.getMaxTotalProfit());
        }
        if (filterCriteria.getMinBuys7d() != null) {
            predicates.add(d -> d.getBuys7d() >= filterCriteria.getMinBuys7d());
        }
        if (filterCriteria.getMaxBuys7d() != null) {
            predicates.add(d -> d.getBuys7d() <= filterCriteria.getMaxBuys7d());
        }
        if (filterCriteria.getMinSells7d() != null) {
            predicates.add(d -> d.getSells7d() >= filterCriteria.getMinSells7d());
        }
        if (filterCriteria.getMaxSells7d() != null) {
            predicates.add(d -> d.getSells7d() <= filterCriteria.getMaxSells7d());
        }
        if (filterCriteria.getMinAvgBuySum() != null) {
            predicates.add(d -> d.getAvgBuySum() >= filterCriteria.getMinAvgBuySum());
        }
        if (filterCriteria.getMaxAvgBuySum() != null) {
            predicates.add(d -> d.getAvgBuySum() <= filterCriteria.getMaxAvgBuySum());
        }
        if (filterCriteria.getMinSolBalance() != null) {
            predicates.add(d -> d.getSolBalance() >= filterCriteria.getMinSolBalance());
        }
        if (filterCriteria.getMaxSolBalance() != null) {
            predicates.add(d -> d.getSolBalance() <= filterCriteria.getMaxSolBalance());
        }
        if (filterCriteria.getMinUniqueTokens() != null) {
            predicates.add(d -> d.getUniqueTokens() >= filterCriteria.getMinUniqueTokens());
        }
        if (filterCriteria.getMaxUniqueTokens() != null) {
            predicates.add(d -> d.getUniqueTokens() <= filterCriteria.getMaxUniqueTokens());
        }

        return predicates.stream().allMatch(predicate -> predicate.test(data));
    }
}