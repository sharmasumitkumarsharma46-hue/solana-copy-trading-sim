package com.starter.solana.service.analyzer.sol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TradingAnalysisParser {

    private static final Pattern DURATION_PATTERN = Pattern.compile("(?:(\\d+)d\\s+)?(?:(\\d+)h\\s+)?(?:(\\d+)min\\s+)?(?:(\\d+)sec)?(?:\\s+(?:|))?");

    public static TradingAnalysis parseTradingAnalysis(String text) {
        TradingAnalysis tradingAnalysis = new TradingAnalysis();

        try (BufferedReader reader = new BufferedReader(new StringReader(text))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Wallet:")) {
                    tradingAnalysis.setWalletAddress(extractValue(line));
                } else if (line.startsWith("Total Orders:")) {
                    tradingAnalysis.setTotalOrders(extractIntValue(line));
                } else if (line.startsWith("Total Trades:")) {
                    tradingAnalysis.setTotalTrades(extractIntValue(line));
                } else if (line.startsWith("Winning Trades:")) {
                    tradingAnalysis.setWinningTrades(extractIntValue(line));
                } else if (line.startsWith("Losing Trades:")) {
                    tradingAnalysis.setLosingTrades(extractIntValue(line));
                } else if (line.startsWith("Unpurchased Pairs:")) {
                    tradingAnalysis.setUnpurchasedPairs(extractIntValue(line));
                } else if (line.startsWith("Sniped Trades:")) {
                    tradingAnalysis.setSnipedTrades(extractIntValue(line));
                } else if (line.startsWith("Over Sold:")) {
                    tradingAnalysis.setOverSold(extractIntValue(line));
                } else if (line.startsWith("Total Volume:")) {
                    tradingAnalysis.setTotalVolume(extractDoubleValue(line));
                } else if (line.startsWith("Net Profit:")) {
                    tradingAnalysis.setNetProfit(extractDoubleValue(line));
                } else if (line.startsWith("ROI:")) {
                    tradingAnalysis.setRoi(extractPercentageValue(line));
                } else if (line.startsWith("Percent ROI:")) {
                    tradingAnalysis.setPercentRoi(extractPercentageValue(line));
                } else if (line.startsWith("Fixed ROI:")) {
                    tradingAnalysis.setFixedRoi(extractPercentageValue(line));
                } else if (line.startsWith("Average Buy Amount:")) {
                    tradingAnalysis.setAverageBuyAmount(extractDoubleValue(line));
                } else if (line.startsWith("Average Gas Fee:")) {
                    tradingAnalysis.setAverageGasFee(extractDoubleValue(line));
                } else if (line.startsWith("Average Jito Tip:")) {
                    tradingAnalysis.setAverageJitoTip(extractDoubleValue(line));
                } else if (line.startsWith("Average Blox Tip:")) {
                    tradingAnalysis.setAverageBloxTip(extractDoubleValue(line));
                } else if (line.startsWith("Win Rate:")) {
                    tradingAnalysis.setWinRate(extractPercentageValue(line));
                } else if (line.startsWith("Average Based RR:")) {
                    tradingAnalysis.setAverageBasedRr(extractDoubleValue(line));
                } else if (line.startsWith("Average R-Factor RR:")) {
                    tradingAnalysis.setAverageRFactorRr(extractDoubleValue(line));
                } else if (line.startsWith("Median Win:")) {
                    tradingAnalysis.setMedianWin(extractDoubleValue(line));
                } else if (line.startsWith("Average Loss:")) {
                    tradingAnalysis.setAverageLoss(extractDoubleValue(line));
                } else if (line.startsWith("Longest Winning Streak:")) {
                    tradingAnalysis.setLongestWinningStreak(extractIntValue(line));
                } else if (line.startsWith("Longest Losing Streak:")) {
                    tradingAnalysis.setLongestLosingStreak(extractIntValue(line));
                } else if (line.startsWith("Max Drawdown:")) {
                    tradingAnalysis.setMaxDrawdown(extractDoubleValue(line));
                } else if (line.startsWith("Max Profit:")) {
                    tradingAnalysis.setMaxProfit(extractDoubleValue(line));
                } else if (line.startsWith("Avg Purchases Before Sales:")) {
                    tradingAnalysis.setAvgPurchasesBeforeSales(extractDoubleValue(line));
                } else if (line.startsWith("Max Purchases Before Sales:")) {
                    tradingAnalysis.setMaxPurchasesBeforeSales(extractIntValue(line));
                } else if (line.startsWith("Fast Orders:")) {
                    tradingAnalysis.setFastOrders(extractIntValue(line));
                } else if (line.startsWith("Average Orders Per Day:")) {
                    tradingAnalysis.setAverageOrdersPerDay(extractDoubleValue(line));
                } else if (line.startsWith("Unique Trading Days:")) {
                    tradingAnalysis.setUniqueTradingDays(extractIntValue(line));
                } else if (line.startsWith("Average Winning Duration:")) {
                    tradingAnalysis.setAverageWinningDuration(parseDurationToMillis(extractValue(line)));
                } else if (line.startsWith("Average Losing Duration:")) {
                    tradingAnalysis.setAverageLosingDuration(parseDurationToMillis(extractValue(line)));
                } else if (line.startsWith("Total PF tokens:")) {
                    String[] values = extractValues(line);
                    tradingAnalysis.setTotalPfTokens(Integer.parseInt(values[0].replaceAll("\\s", "")));
                    tradingAnalysis.setTotalPfTokensPercentage(extractPercentageValue(values[1]));
                } else if (line.startsWith("Migrated tokens:")) {
                    String[] values = extractValues(line);
                    tradingAnalysis.setMigratedTokens(Integer.parseInt(values[0].replaceAll("\\s", "")));
                    tradingAnalysis.setMigratedTokensPercentage(extractPercentageValue(values[1]));
                } else if (line.startsWith(" < 5K")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setLiquidityLessThan5k(Integer.parseInt(values[0].trim()));
                    tradingAnalysis.setMcapLessThan5k(Integer.parseInt(values[1].split("orders")[0].trim()));
                } else if (line.startsWith(" 5K-20K")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setLiquidity5kTo20k(Integer.parseInt(values[0].trim()));
                    tradingAnalysis.setMcap5kTo20k(Integer.parseInt(values[1].split("orders")[0].trim()));
                } else if (line.startsWith(" 20K-50K")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setLiquidity20kTo50k(Integer.parseInt(values[0].trim()));
                    tradingAnalysis.setMcap20kTo50k(Integer.parseInt(values[1].split("orders")[0].trim()));
                } else if (line.startsWith(" 50K-100K")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setLiquidity50kTo100k(Integer.parseInt(values[0].trim()));
                    tradingAnalysis.setMcap50kTo100k(Integer.parseInt(values[1].split("orders")[0].trim()));
                } else if (line.startsWith(" 100K-300K")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setLiquidity100kTo300k(Integer.parseInt(values[0].trim()));
                    tradingAnalysis.setMcap100kTo300k(Integer.parseInt(values[1].split("orders")[0].trim()));
                } else if (line.startsWith(" 300K+")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setLiquidityOver300k(Integer.parseInt(values[0].trim()));
                    tradingAnalysis.setMcapOver300k(Integer.parseInt(values[1].split("orders")[0].trim()));
                } else if (line.startsWith(" Median first entry")) {
                    String[] parts = line.split(":");
                    String[] values = parts[1].trim().split("/");
                    tradingAnalysis.setMedianFirstEntryLiquidity(values[0].trim());
                    tradingAnalysis.setMedianFirstEntryMcap(values[1].trim());
                } else if (line.startsWith("Filtered Orders:")) {
                    tradingAnalysis.setFilteredOrders(extractIntValue(line));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return tradingAnalysis;
    }

    public static String extractValue(String line) {
        return line.substring(line.indexOf(":") + 1).trim();
    }

    private static int extractIntValue(String line) {
        return Integer.parseInt(extractValue(line).split(" ")[0]);
    }

    private static double extractDoubleValue(String line) {
        return Double.parseDouble(extractValue(line).split(" ")[0].replace("$", ""));
    }

    private static double extractPercentageValue(String line) {
        return Double.parseDouble(extractValue(line).split(" ")[0].replace("%", ""));
    }

    private static String[] extractValues(String line) {
        String value = extractValue(line);
        return value.split("/");
    }

    public static long parseDurationToMillis(String duration) {
        Matcher matcher = DURATION_PATTERN.matcher(duration);
        if (matcher.matches()) {
            long days = matcher.group(1) != null ? Long.parseLong(matcher.group(1)) : 0;
            long hours = matcher.group(2) != null ? Long.parseLong(matcher.group(2)) : 0;
            long minutes = matcher.group(3) != null ? Long.parseLong(matcher.group(3)) : 0;
            long seconds = matcher.group(4) != null ? Long.parseLong(matcher.group(4)) : 0;

            return (days * 24 * 60 * 60 + hours * 60 * 60 + minutes * 60 + seconds) * 1000;
        }
        return 0;
    }



}