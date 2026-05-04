package com.starter.solana.service.analyzer.solSqueezer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SolSqueezerAnalysis {
    private String walletAddress;
    private double solBalance;
    private int tradesPeriodDays;
    private int lastTradeHoursAgo;
    private int medianTradeDurationMinutes;
    private double avgTradesPerDay;
    private double avgBuysPerTrade;
    private double avgSellsPerTrade;
    private double avgBuySizeSol;
    private double medianFirstBuyMcap;
    private double avgGasFee;
    private double avgJitoTip;
    private double avgBloxTip;
    private double roiPercentage;
    private double avgTradeRoiPercentage;
    private double pnlSol;
    private double winRatePercentage;
    private int longestWinStreak;
    private int longestLossStreak;
    private int winTrades;
    private int lossTrades;
    private int totalTrades;
    private int fastTradesCount;
    private double fastTradesPercentage;
    private int totalTransactions;
    private int relatedWallets;
}
