package com.starter.solana.service.portfolio.finder;

import com.starter.solana.service.portfolio.PortfolioStats;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
public class PortfolioDataFilter {
    public static List<PortfolioStats> filterData(List<PortfolioStats> dataList, PortfolioFilterParams criteria) {
        List<Predicate<PortfolioStats>> predicates = new ArrayList<>();

        // Overall Statistics
        if (criteria.getMinTotalOrders() != null) {
            predicates.add(data -> data.getTotalOrders() >= criteria.getMinTotalOrders());
        }
        if (criteria.getMaxTotalOrders() != null) {
            predicates.add(data -> data.getTotalOrders() <= criteria.getMaxTotalOrders());
        }
        if (criteria.getMinFilteredOrders() != null) {
            predicates.add(data -> data.getFilteredOrders() >= criteria.getMinFilteredOrders());
        }
        if (criteria.getMaxFilteredOrders() != null) {
            predicates.add(data -> data.getFilteredOrders() <= criteria.getMaxFilteredOrders());
        }
        if (criteria.getMinTotalTrades() != null) {
            predicates.add(data -> data.getTotalTrades() >= criteria.getMinTotalTrades());
        }
        if (criteria.getMaxTotalTrades() != null) {
            predicates.add(data -> data.getTotalTrades() <= criteria.getMaxTotalTrades());
        }
        if (criteria.getMinWinTrades() != null) {
            predicates.add(data -> data.getWinTrades() >= criteria.getMinWinTrades());
        }
        if (criteria.getMaxWinTrades() != null) {
            predicates.add(data -> data.getWinTrades() <= criteria.getMaxWinTrades());
        }
        if (criteria.getMinLossTrades() != null) {
            predicates.add(data -> data.getLossTrades() >= criteria.getMinLossTrades());
        }
        if (criteria.getMaxLossTrades() != null) {
            predicates.add(data -> data.getLossTrades() <= criteria.getMaxLossTrades());
        }

        // Financial Metrics
        if (criteria.getMinNetProfit() != null) {
            predicates.add(data -> data.getNetProfit() >= criteria.getMinNetProfit());
        }
        if (criteria.getMaxNetProfit() != null) {
            predicates.add(data -> data.getNetProfit() <= criteria.getMaxNetProfit());
        }
        if (criteria.getMinRoi() != null) {
            predicates.add(data -> data.getRoi() >= criteria.getMinRoi());
        }
        if (criteria.getMaxRoi() != null) {
            predicates.add(data -> data.getRoi() <= criteria.getMaxRoi());
        }
        if (criteria.getMinFixedRoi() != null) {
            predicates.add(data -> data.getFixedRoi() >= criteria.getMinFixedRoi());
        }
        if (criteria.getMaxFixedRoi() != null) {
            predicates.add(data -> data.getFixedRoi() <= criteria.getMaxFixedRoi());
        }
        if (criteria.getMinAverageBuyAmount() != null) {
            predicates.add(data -> data.getAverageBuyAmount() >= criteria.getMinAverageBuyAmount());
        }
        if (criteria.getMaxAverageBuyAmount() != null) {
            predicates.add(data -> data.getAverageBuyAmount() <= criteria.getMaxAverageBuyAmount());
        }

        // Streak and Performance Metrics
        if (criteria.getMinLongestPositiveStreak() != null) {
            predicates.add(data -> data.getLongestPositiveStreak() >= criteria.getMinLongestPositiveStreak());
        }
        if (criteria.getMaxLongestPositiveStreak() != null) {
            predicates.add(data -> data.getLongestPositiveStreak() <= criteria.getMaxLongestPositiveStreak());
        }
        if (criteria.getMinLongestNegativeStreak() != null) {
            predicates.add(data -> data.getLongestNegativeStreak() >= criteria.getMinLongestNegativeStreak());
        }
        if (criteria.getMaxLongestNegativeStreak() != null) {
            predicates.add(data -> data.getLongestNegativeStreak() <= criteria.getMaxLongestNegativeStreak());
        }
        if (criteria.getMinMaxProfit() != null) {
            predicates.add(data -> data.getMaxProfit() >= criteria.getMinMaxProfit());
        }
        if (criteria.getMaxMaxProfit() != null) {
            predicates.add(data -> data.getMaxProfit() <= criteria.getMaxMaxProfit());
        }
        if (criteria.getMinMaxDrawdown() != null) {
            predicates.add(data -> data.getMaxDrawdown() >= criteria.getMinMaxDrawdown());
        }
        if (criteria.getMaxMaxDrawdown() != null) {
            predicates.add(data -> data.getMaxDrawdown() <= criteria.getMaxMaxDrawdown());
        }

        // Trading Statistics
        if (criteria.getMinAverageWin() != null) {
            predicates.add(data -> data.getAverageWin() >= criteria.getMinAverageWin());
        }
        if (criteria.getMaxAverageWin() != null) {
            predicates.add(data -> data.getAverageWin() <= criteria.getMaxAverageWin());
        }
        if (criteria.getMinAverageLoss() != null) {
            predicates.add(data -> data.getAverageLoss() >= criteria.getMinAverageLoss());
        }
        if (criteria.getMaxAverageLoss() != null) {
            predicates.add(data -> data.getAverageLoss() <= criteria.getMaxAverageLoss());
        }
        if (criteria.getMinMedianWin() != null) {
            predicates.add(data -> data.getMedianWin() >= criteria.getMinMedianWin());
        }
        if (criteria.getMaxMedianWin() != null) {
            predicates.add(data -> data.getMedianWin() <= criteria.getMaxMedianWin());
        }
        if (criteria.getMinMedianLoss() != null) {
            predicates.add(data -> data.getMedianLoss() >= criteria.getMinMedianLoss());
        }
        if (criteria.getMaxMedianLoss() != null) {
            predicates.add(data -> data.getMedianLoss() <= criteria.getMaxMedianLoss());
        }
        if (criteria.getMinWinRate() != null) {
            predicates.add(data -> data.getWinRate() >= criteria.getMinWinRate());
        }
        if (criteria.getMaxWinRate() != null) {
            predicates.add(data -> data.getWinRate() <= criteria.getMaxWinRate());
        }

        // Time and Activity Metrics
        if (criteria.getMinUniqueTradingDays() != null) {
            predicates.add(data -> data.getUniqueTradingDays() >= criteria.getMinUniqueTradingDays());
        }
        if (criteria.getMaxUniqueTradingDays() != null) {
            predicates.add(data -> data.getUniqueTradingDays() <= criteria.getMaxUniqueTradingDays());
        }
        if (criteria.getMinAverageOrdersPerDay() != null) {
            predicates.add(data -> data.getAverageOrdersPerDay() >= criteria.getMinAverageOrdersPerDay());
        }
        if (criteria.getMaxAverageOrdersPerDay() != null) {
            predicates.add(data -> data.getAverageOrdersPerDay() <= criteria.getMaxAverageOrdersPerDay());
        }
        if (criteria.getMinFastOrders() != null) {
            predicates.add(data -> data.getFastOrders() >= criteria.getMinFastOrders());
        }
        if (criteria.getMaxFastOrders() != null) {
            predicates.add(data -> data.getFastOrders() <= criteria.getMaxFastOrders());
        }

        if (criteria.getMinAveragePurchasesBeforeSale() != null) {
            predicates.add(data -> data.getAveragePurchasesBeforeSale() >= criteria.getMinAveragePurchasesBeforeSale());
        }
        if (criteria.getMaxAveragePurchasesBeforeSale() != null) {
            predicates.add(data -> data.getAveragePurchasesBeforeSale() <= criteria.getMaxAveragePurchasesBeforeSale());
        }
        if (criteria.getMinMaxPurchasesBeforeSale() != null) {
            predicates.add(data -> data.getMaxPurchasesBeforeSale() >= criteria.getMinMaxPurchasesBeforeSale());
        }
        if (criteria.getMaxMaxPurchasesBeforeSale() != null) {
            predicates.add(data -> data.getMaxPurchasesBeforeSale() <= criteria.getMaxMaxPurchasesBeforeSale());
        }

        if (criteria.getWalletAddress() != null) {
            predicates.add(data -> data.getWalletAddress().equals(criteria.getWalletAddress()));
        }

        List<PortfolioStats> filtered = filter(dataList, predicates);
        log.info("Filtered down to {} portfolios from initial {} records", filtered.size(), dataList.size());
        return filtered;
    }

    private static List<PortfolioStats> filter(List<PortfolioStats> dataList, List<Predicate<PortfolioStats>> predicates) {
        return dataList.stream()
                .filter(predicates.stream().reduce(x -> true, Predicate::and))
                .toList();
    }
}