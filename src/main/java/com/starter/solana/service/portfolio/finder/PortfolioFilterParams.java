package com.starter.solana.service.portfolio.finder;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PortfolioFilterParams implements FilterCriteria {
    private String walletAddress;
    private LocalDateTime minCreatedDateTime;
    private LocalDateTime maxCreatedDateTime;

    // Overall Statistics
    private Double minTotalOrders;
    private Double maxTotalOrders;
    private Double minFilteredOrders;
    private Double maxFilteredOrders;
    private Double minTotalTrades;
    private Double maxTotalTrades;
    private Double minWinTrades;
    private Double maxWinTrades;
    private Double minLossTrades;
    private Double maxLossTrades;

    // Financial Metrics
    private Double minNetProfit;
    private Double maxNetProfit;
    private Double minRoi;
    private Double maxRoi;
    private Double minFixedRoi;
    private Double maxFixedRoi;
    private Double minAverageBuyAmount;
    private Double maxAverageBuyAmount;

    // Performance Metrics
    private Integer minLongestPositiveStreak;
    private Integer maxLongestPositiveStreak;
    private Integer minLongestNegativeStreak;
    private Integer maxLongestNegativeStreak;
    private Double minMaxProfit;
    private Double maxMaxProfit;
    private Double minMaxDrawdown;
    private Double maxMaxDrawdown;
    private Double minAverageWin;
    private Double maxAverageWin;
    private Double minAverageLoss;
    private Double maxAverageLoss;
    private Double minMedianWin;
    private Double maxMedianWin;
    private Double minMedianLoss;
    private Double maxMedianLoss;
    private Double minWinRate;
    private Double maxWinRate;

    // Time Characteristics
    private Long minUniqueTradingDays;
    private Long maxUniqueTradingDays;
    private Double minAverageOrdersPerDay;
    private Double maxAverageOrdersPerDay;
    private Integer minFastOrders;
    private Integer maxFastOrders;

    // Trading Behavior
    private Double minAveragePurchasesBeforeSale;
    private Double maxAveragePurchasesBeforeSale;
    private Integer minMaxPurchasesBeforeSale;
    private Integer maxMaxPurchasesBeforeSale;

    // --- Other Metrics ---
    private Double minAverageWinToAverageLossRatio;
    private Double maxAverageWinToAverageLossRatio;

    private Double minMaxProfitDividedByNetProfit;
    private Double maxMaxProfitDividedByNetProfit;

    private Double minMaxDrawdownDividedByAverageBuyAmount;
    private Double maxMaxDrawdownDividedByAverageBuyAmount;

    private Double minFastOrdersToTotalOrders;
    private Double maxFastOrdersToTotalOrders;

    private Double minRoiToMaxProfitDividedByNetProfit;
    private Double maxRoiToMaxProfitDividedByNetProfit;
}