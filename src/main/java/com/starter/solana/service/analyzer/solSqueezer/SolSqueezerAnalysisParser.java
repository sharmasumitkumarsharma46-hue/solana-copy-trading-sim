package com.starter.solana.service.analyzer.solSqueezer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SolSqueezerAnalysisParser {
    private static final Pattern WALLET_ADDRESS_PATTERN = Pattern.compile("(\\w{44})");
    private static final Pattern SOL_BALANCE_PATTERN = Pattern.compile(" Balance: (\\d+\\.?\\d*) SOL");
    private static final Pattern TRADES_PERIOD_PATTERN = Pattern.compile("- Trades Period: (\\d+) days");
    private static final Pattern LAST_TRADE_PATTERN = Pattern.compile(" Last Trade: (\\d+) h ago");
    private static final Pattern MEDIAN_TRADE_DURATION_PATTERN = Pattern.compile("- Median Trade Duration: (\\d+) min");
    private static final Pattern AVG_TRADES_PER_DAY_PATTERN = Pattern.compile(" Avg Trades Per Day: (\\d+\\.?\\d*)");
    private static final Pattern AVG_TRADES_BUYS_SELLS_PATTERN = Pattern.compile("' Avg Trade Buys/Sells: (\\d+\\.?\\d*) / (\\d+\\.?\\d*)");
    private static final Pattern AVG_BUY_SIZE_PATTERN = Pattern.compile("' Avg Buy Size: (\\d+\\.?\\d*) SOL");
    private static final Pattern MEDIAN_FIRST_BUY_MCAP_PATTERN = Pattern.compile("' Median 1st Buy Mcap: (\\d+)K");
    private static final Pattern ROI_PATTERN = Pattern.compile(" ROI: (\\d+)%");
    private static final Pattern AVG_TRADE_ROI_PATTERN = Pattern.compile("Avg Trade ROI: (\\d+)%");
    private static final Pattern PNL_PATTERN = Pattern.compile("' PnL: (\\d+\\.?\\d*) SOL \\(\\$([\\d,]+)\\)");
    private static final Pattern WINRATE_PATTERN = Pattern.compile(" WinRate: (\\d+)%");
    private static final Pattern WIN_STREAK_PATTERN = Pattern.compile(" Longest Win Streak: (\\d+)");
    private static final Pattern LOSS_STREAK_PATTERN = Pattern.compile(" Longest Loss Streak: (\\d+)");
    private static final Pattern WIN_TRADES_PATTERN = Pattern.compile(" Win Trades: (\\d+)");
    private static final Pattern LOSS_TRADES_PATTERN = Pattern.compile(" Loss Trades: (\\d+)");
    private static final Pattern TOTAL_TRADES_PATTERN = Pattern.compile("- Total Trades: (\\d+)");
    private static final Pattern FAST_TRADES_PATTERN = Pattern.compile("  Fast Trades < 1 min: (\\d+) \\((\\d+)%\\)");
    private static final Pattern TOTAL_TX_PATTERN = Pattern.compile("- Total Tx: (\\d+)\\+");
    private static final Pattern RELATED_WALLETS_PATTERN = Pattern.compile("- Related Wallets: (\\d+)");

    public static SolSqueezerAnalysis parse(String message) {
        SolSqueezerAnalysis analysis = new SolSqueezerAnalysis();

        Matcher matcher = WALLET_ADDRESS_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setWalletAddress(matcher.group(1));
        }

        matcher = SOL_BALANCE_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setSolBalance(Double.parseDouble(matcher.group(1)));
        }

        matcher = TRADES_PERIOD_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setTradesPeriodDays(Integer.parseInt(matcher.group(1)));
        }

        matcher = LAST_TRADE_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setLastTradeHoursAgo(Integer.parseInt(matcher.group(1)));
        }

        matcher = MEDIAN_TRADE_DURATION_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setMedianTradeDurationMinutes(Integer.parseInt(matcher.group(1)));
        }

        matcher = AVG_TRADES_PER_DAY_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setAvgTradesPerDay(Double.parseDouble(matcher.group(1)));
        }

        matcher = AVG_TRADES_BUYS_SELLS_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setAvgBuysPerTrade(Double.parseDouble(matcher.group(1)));
            analysis.setAvgSellsPerTrade(Double.parseDouble(matcher.group(2)));
        }

        matcher = AVG_BUY_SIZE_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setAvgBuySizeSol(Double.parseDouble(matcher.group(1)));
        }

        matcher = MEDIAN_FIRST_BUY_MCAP_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setMedianFirstBuyMcap(Double.parseDouble(matcher.group(1)) * 1000); // Convert K to actual value
        }

        matcher = ROI_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setRoiPercentage(Double.parseDouble(matcher.group(1)));
        }

        matcher = AVG_TRADE_ROI_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setAvgTradeRoiPercentage(Double.parseDouble(matcher.group(1)));
        }

        matcher = PNL_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setPnlSol(Double.parseDouble(matcher.group(1)));
        }

        matcher = WINRATE_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setWinRatePercentage(Double.parseDouble(matcher.group(1)));
        }

        matcher = WIN_STREAK_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setLongestWinStreak(Integer.parseInt(matcher.group(1)));
        }

        matcher = LOSS_STREAK_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setLongestLossStreak(Integer.parseInt(matcher.group(1)));
        }

        matcher = WIN_TRADES_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setWinTrades(Integer.parseInt(matcher.group(1)));
        }

        matcher = LOSS_TRADES_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setLossTrades(Integer.parseInt(matcher.group(1)));
        }

        matcher = TOTAL_TRADES_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setTotalTrades(Integer.parseInt(matcher.group(1)));
        }

        matcher = FAST_TRADES_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setFastTradesCount(Integer.parseInt(matcher.group(1)));
            analysis.setFastTradesPercentage(Double.parseDouble(matcher.group(2)));
        }

        matcher = TOTAL_TX_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setTotalTransactions(Integer.parseInt(matcher.group(1)));
        }

        matcher = RELATED_WALLETS_PATTERN.matcher(message);
        if (matcher.find()) {
            analysis.setRelatedWallets(Integer.parseInt(matcher.group(1)));
        }

        return analysis;
    }
}