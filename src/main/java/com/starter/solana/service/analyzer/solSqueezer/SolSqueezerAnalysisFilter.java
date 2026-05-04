package com.starter.solana.service.analyzer.solSqueezer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class SolSqueezerAnalysisFilter {
    public static boolean matchesCriteria(SolSqueezerAnalysis data, SolSqueezerAnalysisFilterCriteria filterCriteria) {
        List<Predicate<SolSqueezerAnalysis>> predicates = new ArrayList<>();

        if (filterCriteria.getMinSolBalance() != null) {
            predicates.add(d -> d.getSolBalance() >= filterCriteria.getMinSolBalance());
        }
        if (filterCriteria.getMaxSolBalance() != null) {
            predicates.add(d -> d.getSolBalance() <= filterCriteria.getMaxSolBalance());
        }
        if (filterCriteria.getMinTradesPeriodDays() != null) {
            predicates.add(d -> d.getTradesPeriodDays() >= filterCriteria.getMinTradesPeriodDays());
        }
        if (filterCriteria.getMaxTradesPeriodDays() != null) {
            predicates.add(d -> d.getTradesPeriodDays() <= filterCriteria.getMaxTradesPeriodDays());
        }
        if (filterCriteria.getMinLastTradeHoursAgo() != null) {
            predicates.add(d -> d.getLastTradeHoursAgo() >= filterCriteria.getMinLastTradeHoursAgo());
        }
        if (filterCriteria.getMaxLastTradeHoursAgo() != null) {
            predicates.add(d -> d.getLastTradeHoursAgo() <= filterCriteria.getMaxLastTradeHoursAgo());
        }
        if (filterCriteria.getMinMedianTradeDurationMinutes() != null) {
            predicates.add(d -> d.getMedianTradeDurationMinutes() >= filterCriteria.getMinMedianTradeDurationMinutes());
        }
        if (filterCriteria.getMaxMedianTradeDurationMinutes() != null) {
            predicates.add(d -> d.getMedianTradeDurationMinutes() <= filterCriteria.getMaxMedianTradeDurationMinutes());
        }
        if (filterCriteria.getMinAvgTradesPerDay() != null) {
            predicates.add(d -> d.getAvgTradesPerDay() >= filterCriteria.getMinAvgTradesPerDay());
        }
        if (filterCriteria.getMaxAvgTradesPerDay() != null) {
            predicates.add(d -> d.getAvgTradesPerDay() <= filterCriteria.getMaxAvgTradesPerDay());
        }
        if (filterCriteria.getMinAvgBuySizeSol() != null) {
            predicates.add(d -> d.getAvgBuySizeSol() >= filterCriteria.getMinAvgBuySizeSol());
        }
        if (filterCriteria.getMaxAvgBuySizeSol() != null) {
            predicates.add(d -> d.getAvgBuySizeSol() <= filterCriteria.getMaxAvgBuySizeSol());
        }
        if (filterCriteria.getMinMedianFirstBuyMcap() != null) {
            predicates.add(d -> d.getMedianFirstBuyMcap() >= filterCriteria.getMinMedianFirstBuyMcap());
        }
        if (filterCriteria.getMaxMedianFirstBuyMcap() != null) {
            predicates.add(d -> d.getMedianFirstBuyMcap() <= filterCriteria.getMaxMedianFirstBuyMcap());
        }
        if (filterCriteria.getMinRoiPercentage() != null) {
            predicates.add(d -> d.getRoiPercentage() >= filterCriteria.getMinRoiPercentage());
        }
        if (filterCriteria.getMaxRoiPercentage() != null) {
            predicates.add(d -> d.getRoiPercentage() <= filterCriteria.getMaxRoiPercentage());
        }
        if (filterCriteria.getMinPnlSol() != null) {
            predicates.add(d -> d.getPnlSol() >= filterCriteria.getMinPnlSol());
        }
        if (filterCriteria.getMaxPnlSol() != null) {
            predicates.add(d -> d.getPnlSol() <= filterCriteria.getMaxPnlSol());
        }
        if (filterCriteria.getMinWinRatePercentage() != null) {
            predicates.add(d -> d.getWinRatePercentage() >= filterCriteria.getMinWinRatePercentage());
        }
        if (filterCriteria.getMaxWinRatePercentage() != null) {
            predicates.add(d -> d.getWinRatePercentage() <= filterCriteria.getMaxWinRatePercentage());
        }
        if (filterCriteria.getMinWinStreak() != null) {
            predicates.add(d -> d.getLongestWinStreak() >= filterCriteria.getMinWinStreak());
        }
        if (filterCriteria.getMaxWinStreak() != null) {
            predicates.add(d -> d.getLongestWinStreak() <= filterCriteria.getMaxWinStreak());
        }
        if (filterCriteria.getMinTotalTrades() != null) {
            predicates.add(d -> d.getTotalTrades() >= filterCriteria.getMinTotalTrades());
        }
        if (filterCriteria.getMaxTotalTrades() != null) {
            predicates.add(d -> d.getTotalTrades() <= filterCriteria.getMaxTotalTrades());
        }
        if (filterCriteria.getMinFastTradesPercentage() != null) {
            predicates.add(d -> d.getFastTradesPercentage() >= filterCriteria.getMinFastTradesPercentage());
        }
        if (filterCriteria.getMaxFastTradesPercentage() != null) {
            predicates.add(d -> d.getFastTradesPercentage() <= filterCriteria.getMaxFastTradesPercentage());
        }
        if (filterCriteria.getMinTotalTransactions() != null) {
            predicates.add(d -> d.getTotalTransactions() >= filterCriteria.getMinTotalTransactions());
        }
        if (filterCriteria.getMaxTotalTransactions() != null) {
            predicates.add(d -> d.getTotalTransactions() <= filterCriteria.getMaxTotalTransactions());
        }

        return predicates.stream().allMatch(predicate -> predicate.test(data));
    }
}