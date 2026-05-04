package com.starter.solana.service.analyzer.sol;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO do przechowywania wszystkich moliwych parametrw filtrowania dla TradingAnalysis.
 * Wszystkie pola s opcjonalne (mog by null).
 */
@Data
public class TradingAnalysisFilterParams {

    //--- Date creation ---
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss[.SSS][XXX]")
    private LocalDateTime minCreatedDateTime;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss[.SSS][XXX]")
    private LocalDateTime maxCreatedDateTime;

    // --- Wallet address ---
    private String walletAddress;

    // --- Overall Statistics ---
    private Integer minTotalOrders;
    private Integer maxTotalOrders;

    private Integer minTotalTrades;
    private Integer maxTotalTrades;

    private Integer minWinningTrades;
    private Integer maxWinningTrades;

    private Integer minLosingTrades;
    private Integer maxLosingTrades;

    private Integer minUnpurchasedPairs;
    private Integer maxUnpurchasedPairs;

    private Integer minSnipedTrades;
    private Integer maxSnipedTrades;

    private Integer minOverSold;
    private Integer maxOverSold;

    // --- Financial Metrics ---
    private Double minTotalVolume;
    private Double maxTotalVolume;

    private Double minNetProfit;
    private Double maxNetProfit;

    private Double minRoi;
    private Double maxRoi;

    private Double minPercentRoi;
    private Double maxPercentRoi;

    private Double minFixedRoi;
    private Double maxFixedRoi;

    private Double minAverageBuyAmount;
    private Double maxAverageBuyAmount;

    private Double minAverageGasFee;
    private Double maxAverageGasFee;

    private Double minAverageJitoTip;
    private Double maxAverageJitoTip;

    private Double minAverageBloxTip;
    private Double maxAverageBloxTip;

    // --- Performance Metrics ---
    private Double minWinRate;
    private Double maxWinRate;

    private Double minAverageBasedRr;
    private Double maxAverageBasedRr;

    private Double minAverageRFactorRr;
    private Double maxAverageRFactorRr;

    private Double minMedianWin;
    private Double maxMedianWin;

    private Double minAverageLoss;
    private Double maxAverageLoss;

    private Integer minLongestWinningStreak;
    private Integer maxLongestWinningStreak;

    private Integer minLongestLosingStreak;
    private Integer maxLongestLosingStreak;

    private Double minMaxDrawdown;
    private Double maxMaxDrawdown;

    private Double minMaxProfit;
    private Double maxMaxProfit;

    private Double minAvgPurchasesBeforeSales;
    private Double maxAvgPurchasesBeforeSales;

    private Integer minMaxPurchasesBeforeSales;
    private Integer maxMaxPurchasesBeforeSales;

    // --- Time Characteristics ---
    private Integer minFastOrders;
    private Integer maxFastOrders;

    private Double minAverageOrdersPerDay;
    private Double maxAverageOrdersPerDay;

    private Integer minUniqueTradingDays;
    private Integer maxUniqueTradingDays;

    private Long minAverageWinningDuration;
    private Long maxAverageWinningDuration;

    private Long minAverageLosingDuration;
    private Long maxAverageLosingDuration;

    // --- Pumpfun Metrics ---
    private Integer minTotalPfTokens;
    private Integer maxTotalPfTokens;

    private Double minTotalPfTokensPercentage;
    private Double maxTotalPfTokensPercentage;

    private Integer minMigratedTokens;
    private Integer maxMigratedTokens;

    private Double minMigratedTokensPercentage;
    private Double maxMigratedTokensPercentage;

    // --- MCAP Characteristics ---
    private Integer minMcapLessThan5k;
    private Integer maxMcapLessThan5k;

    private Integer minMcap5kTo20k;
    private Integer maxMcap5kTo20k;

    private Integer minMcap20kTo50k;
    private Integer maxMcap20kTo50k;

    private Integer minMcap50kTo100k;
    private Integer maxMcap50kTo100k;

    private Integer minMcap100kTo300k;
    private Integer maxMcap100kTo300k;

    private Integer minMcapOver300k;
    private Integer maxMcapOver300k;

    // --- Liquidity Characteristics ---
    private Integer minLiquidityLessThan5k;
    private Integer maxLiquidityLessThan5k;

    private Integer minLiquidity5kTo20k;
    private Integer maxLiquidity5kTo20k;

    private Integer minLiquidity20kTo50k;
    private Integer maxLiquidity20kTo50k;

    private Integer minLiquidity50kTo100k;
    private Integer maxLiquidity50kTo100k;

    private Integer minLiquidity100kTo300k;
    private Integer maxLiquidity100kTo300k;

    private Integer minLiquidityOver300k;
    private Integer maxLiquidityOver300k;

    // --- Other Metrics ---
    private Integer minFilteredOrders;
    private Integer maxFilteredOrders;

    private Double minBaseRRTimesWinRate;
    private Double maxBaseRRTimesWinRate;

    private Double minMedianWinToAverageLossRatio;
    private Double maxMedianWinToAverageLossRatio;

    private Double minMaxProfitDividedByNetProfit;
    private Double maxMaxProfitDividedByNetProfit;

    private Double minMaxDrawdownDividedByAverageBuyAmount;
    private Double maxMaxDrawdownDividedByAverageBuyAmount;

    private Double minFastOrdersToTotalOrders;
    private Double maxFastOrdersToTotalOrders;

    private Double minRoiToMaxProfitDividedByNetProfit;
    private Double maxRoiToMaxProfitDividedByNetProfit;

    private Double minPriceImpactRatio;
    private Double maxPriceImpactRatio;
}