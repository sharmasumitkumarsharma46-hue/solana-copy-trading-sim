package com.starter.solana.service.analyzer.sol;

import com.starter.solana.service.notion.dto.PromisingWallets;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "trading_analysis")
public class TradingAnalysis implements PromisingWallets {
    @Id
    private String id;

    @Indexed(unique = true)
    private String walletAddress;

    // Overall Statistics
    private int totalOrders;
    private int totalTrades;
    private int winningTrades;
    private int losingTrades;
    private int unpurchasedPairs;
    private int snipedTrades;
    private int overSold;

    // Financial Metrics
    private double totalVolume;
    private double netProfit;
    private double roi;
    private double percentRoi;
    private double fixedRoi;
    private double averageBuyAmount;
    private double averageGasFee;
    private double averageJitoTip;
    private double averageBloxTip;

    // Performance Metrics
    private double winRate;
    private double averageBasedRr;
    private double averageRFactorRr;
    private double medianWin;
    private double averageLoss;
    private int longestWinningStreak;
    private int longestLosingStreak;
    private double maxDrawdown;
    private double maxProfit;
    private double avgPurchasesBeforeSales;
    private int maxPurchasesBeforeSales;

    // Time Characteristics
    private int fastOrders;
    private double averageOrdersPerDay;
    private int uniqueTradingDays;
    private long averageWinningDuration; // in miliseconds
    private long averageLosingDuration; // in miliseconds

    // Pumpfun Metrics
    private int totalPfTokens;
    private double totalPfTokensPercentage;
    private int migratedTokens;
    private double migratedTokensPercentage;

    // MCAP Characteristics
    private int mcapLessThan5k;
    private int mcap5kTo20k;
    private int mcap20kTo50k;
    private int mcap50kTo100k;
    private int mcap100kTo300k;
    private int mcapOver300k;
    private String medianFirstEntryMcap;

    // Liquidity Characteristics
    private int liquidityLessThan5k;
    private int liquidity5kTo20k;
    private int liquidity20kTo50k;
    private int liquidity50kTo100k;
    private int liquidity100kTo300k;
    private int liquidityOver300k;
    private String medianFirstEntryLiquidity;

    private int filteredOrders;


    @Override
    public String getFullReport() {
        return TradingAnalysisFormatter.format(this);
    }
}

