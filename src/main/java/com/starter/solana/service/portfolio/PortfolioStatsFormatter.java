package com.starter.solana.service.portfolio;

public class PortfolioStatsFormatter {

    public static String format(PortfolioStats stats) {
        if (stats == null) return "";

        StringBuilder report = new StringBuilder();

        report.append(" Trading Analysis Results\n\n");

        // Wallet Address
        report.append("Wallet: ").append(stats.getWalletAddress()).append("\n\n");

        // Overall Statistics
        report.append(" Overall Statistics:\n");
        report.append(String.format("Total Orders: %.0f '\n", stats.getTotalOrders()));
        report.append(String.format("Total Trades: %.0f \n", stats.getTotalTrades()));
        report.append(String.format("Winning Trades: %.0f\n", stats.getWinTrades()));
        report.append(String.format("Losing Trades: %.0f\n", stats.getLossTrades()));
        report.append("\n");

        // Financial Metrics
        report.append("' Financial Metrics:\n");
        report.append(String.format("Net Profit: %.2f$ '\n", stats.getNetProfit()));
        report.append(String.format("ROI: %.2f%%\n", stats.getRoi()));
        report.append(String.format("Fixed ROI: %.2f%% ''\n", stats.getFixedRoi()));
        report.append(String.format("Average Buy Amount: %.2f$ '\n", stats.getAverageBuyAmount()));
        report.append("\n");

        // Performance Metrics
        report.append(" Performance Metrics:\n");
        report.append(String.format("Win Rate: %.2f%% \n", stats.getWinRate()));
        report.append(String.format("Longest Winning Streak: %d \n", stats.getLongestPositiveStreak()));
        report.append(String.format("Longest Losing Streak: %d '\n", stats.getLongestNegativeStreak()));
        report.append(String.format("Max Drawdown: %.2f$ '\n", stats.getMaxDrawdown()));
        report.append(String.format("Max Profit: %.2f$ '\n", stats.getMaxProfit()));
        report.append(String.format("Average Win: %.2f$\n", stats.getAverageWin()));
        report.append(String.format("Average Loss: %.2f$ \n", stats.getAverageLoss()));
        report.append(String.format("Median Win: %.2f$\n", stats.getMedianWin()));
        report.append(String.format("Median Loss: %.2f$\n", stats.getMedianLoss()));
        report.append("\n");

        // Time Characteristics
        report.append(" Time Characteristics:\n");
        report.append(String.format("Fast Orders: %d -\n", stats.getFastOrders()));
        report.append(String.format("Average Orders Per Day: %.2f \n", stats.getAverageOrdersPerDay()));
        report.append(String.format("Unique Trading Days: %d \n", stats.getUniqueTradingDays()));
        report.append("\n");

        // Purchase Metrics
        report.append(" Purchase Metrics:\n");
        report.append(String.format("Average Purchases Before Sale: %.2f\n", stats.getAveragePurchasesBeforeSale()));
        report.append(String.format("Max Purchases Before Sale: %d \n", stats.getMaxPurchasesBeforeSale()));
        report.append("\n");

        report.append(String.format("Filtered Orders: %.0f \n", stats.getFilteredOrders()));

        return report.toString();
    }

}