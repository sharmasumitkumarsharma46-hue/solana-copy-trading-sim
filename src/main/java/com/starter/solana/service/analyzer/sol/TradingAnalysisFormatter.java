package com.starter.solana.service.analyzer.sol;

public class TradingAnalysisFormatter {

    public static String format(TradingAnalysis analysis) {
        if (analysis == null) return "";

        StringBuilder report = new StringBuilder();

        report.append("Trading Analysis Results\n\n");

        report.append("Wallet: ").append(analysis.getWalletAddress()).append("\n\n");

        report.append("Overall Statistics:\n");
        report.append(String.format("Total Orders: %d\n", analysis.getTotalOrders()));
        report.append(String.format("Total Trades: %d\n", analysis.getTotalTrades()));
        report.append(String.format("Winning Trades: %d\n", analysis.getWinningTrades()));
        report.append(String.format("Losing Trades: %d\n", analysis.getLosingTrades()));
        report.append(String.format("Unpurchased Pairs: %d\n", analysis.getUnpurchasedPairs()));
        report.append(String.format("Sniped Trades: %d\n", analysis.getSnipedTrades()));
        report.append(String.format("Over Sold: %d\n", analysis.getOverSold()));
        report.append("\n");

        report.append("Financial Metrics:\n");
        report.append(String.format("Total Volume: %.2f$\n", analysis.getTotalVolume()));
        report.append(String.format("Net Profit: %.2f$\n", analysis.getNetProfit()));
        report.append(String.format("ROI: %.2f%%\n", analysis.getRoi()));
        report.append(String.format("Percent ROI: %.2f%%\n", analysis.getPercentRoi()));
        report.append(String.format("Fixed ROI: %.2f%%\n", analysis.getFixedRoi()));
        report.append(String.format("Average Buy Amount: %.2f$\n", analysis.getAverageBuyAmount()));
        report.append(String.format("Average Gas Fee: %.5f SOL\n", analysis.getAverageGasFee()));
        report.append(String.format("Average Jito Tip: %.5f SOL\n", analysis.getAverageJitoTip()));
        report.append(String.format("Average Blox Tip: %.5f SOL\n", analysis.getAverageBloxTip()));
        report.append("\n");

        report.append("Performance Metrics:\n");
        report.append(String.format("Win Rate: %.2f%%\n", analysis.getWinRate()));
        report.append(String.format("Average Based RR: %.2f\n", analysis.getAverageBasedRr()));
        report.append(String.format("Average R-Factor RR: %.2f\n", analysis.getAverageRFactorRr()));
        report.append(String.format("Median Win: %.2f$\n", analysis.getMedianWin()));
        report.append(String.format("Average Loss: %.2f$\n", analysis.getAverageLoss()));
        report.append(String.format("Longest Winning Streak: %d\n", analysis.getLongestWinningStreak()));
        report.append(String.format("Longest Losing Streak: %d\n", analysis.getLongestLosingStreak()));
        report.append(String.format("Max Drawdown: %.2f$\n", analysis.getMaxDrawdown()));
        report.append(String.format("Max Profit: %.2f$\n", analysis.getMaxProfit()));
        report.append(String.format("Avg Purchases Before Sales: %.2f\n", analysis.getAvgPurchasesBeforeSales()));
        report.append(String.format("Max Purchases Before Sales: %d\n", analysis.getMaxPurchasesBeforeSales()));
        report.append("\n");

        report.append("Time Characteristics:\n");
        report.append(String.format("Fast Orders: %d\n", analysis.getFastOrders()));
        report.append(String.format("Average Orders Per Day: %.2f\n", analysis.getAverageOrdersPerDay()));
        report.append(String.format("Unique Trading Days: %d\n", analysis.getUniqueTradingDays()));
        report.append(String.format("Average Winning Duration: %s\n", formatDuration(analysis.getAverageWinningDuration())));
        report.append(String.format("Average Losing Duration: %s\n", formatDuration(analysis.getAverageLosingDuration())));
        report.append("\n");

        report.append("Pumpfun Metrics:\n");
        report.append(String.format("Total PF tokens: %d / %.2f%%\n",
                analysis.getTotalPfTokens(), analysis.getTotalPfTokensPercentage()));
        report.append(String.format("Migrated tokens: %d / %.2f%%\n",
                analysis.getMigratedTokens(), analysis.getMigratedTokensPercentage()));
        report.append("\n");

        report.append("Liquidity / MCAP purchase spread:\n");
        report.append(String.format(" < 5K     : %d / %d orders\n",
                analysis.getLiquidityLessThan5k(), analysis.getMcapLessThan5k()));
        report.append(String.format(" 5K-20K   : %d / %d orders\n",
                analysis.getLiquidity5kTo20k(), analysis.getMcap5kTo20k()));
        report.append(String.format(" 20K-50K  : %d / %d orders\n",
                analysis.getLiquidity20kTo50k(), analysis.getMcap20kTo50k()));
        report.append(String.format(" 50K-100K : %d / %d orders\n",
                analysis.getLiquidity50kTo100k(), analysis.getMcap50kTo100k()));
        report.append(String.format(" 100K-300K: %d / %d orders\n",
                analysis.getLiquidity100kTo300k(), analysis.getMcap100kTo300k()));
        report.append(String.format(" 300K+    : %d / %d orders\n",
                analysis.getLiquidityOver300k(), analysis.getMcapOver300k()));
        report.append(String.format(" Median first entry: %s / %s\n",
                analysis.getMedianFirstEntryLiquidity(), analysis.getMedianFirstEntryMcap()));
        report.append("\n");

        report.append(String.format("Filtered Orders: %d\n", analysis.getFilteredOrders()));

        return report.toString();
    }

    private static String formatDuration(long milliseconds) {
        long seconds = milliseconds / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%dmin %dsec", minutes, seconds);
    }
}
