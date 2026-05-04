package com.starter.solana.service.analyzer.gmgn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SmartMoneyAnalysisParser {
    private static final Pattern WALLET_ADDRESS_PATTERN = Pattern.compile("(\\w{44})");
    private static final Pattern PNL_7D_PATTERN = Pattern.compile("7d Pnl: ([+-]?\\d+\\.?\\d*)%");
    private static final Pattern REALIZED_PROFIT_7D_PATTERN = Pattern.compile("7d Realized Profit: ([+-]?\\$?\\d+\\.?\\d*)(K|M)?");
    private static final Pattern WINRATE_7D_PATTERN = Pattern.compile("7d Winrate: (\\d+\\.?\\d*)%");
    private static final Pattern UNREALIZED_PROFITS_PATTERN = Pattern.compile("()?Unrealized Profits: (.) ([+-]?\\$?\\d+\\.?\\d*)(K|M)?([+-]?\\d+\\.?\\d*)%");
    private static final Pattern TOTAL_PROFIT_PATTERN = Pattern.compile("()?Total Profit: (.) ([+-]?\\$?\\d+\\.?\\d*)(K|M)?([+-]?\\d+\\.?\\d*)%");
    private static final Pattern BUYS_SELLS_7D_PATTERN = Pattern.compile("7d Buys/Sells: (\\d+)/(\\d+)");
    private static final Pattern AVG_BUY_SUM_PATTERN = Pattern.compile("Avg Buy Sum: (\\d+\\.?\\d*) SOL");
    private static final Pattern SOL_BALANCE_PATTERN = Pattern.compile("SOL Balance: (\\d+\\.?\\d*) SOL");
    private static final Pattern UNIQUE_TOKENS_PATTERN = Pattern.compile("Unique Tokens: Total (\\d+)");

    public static SmartMoneyAnalysis parse(String message) {
        SmartMoneyAnalysis smartMoneyAnalysis = new SmartMoneyAnalysis();

        Matcher matcher = WALLET_ADDRESS_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setWalletAddress(matcher.group(1));
        }

        matcher = PNL_7D_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setPnl7d(Double.parseDouble(matcher.group(1)));
        }

        matcher = REALIZED_PROFIT_7D_PATTERN.matcher(message);
        if (matcher.find()) {
            double realizedProfit7d = Double.parseDouble(matcher.group(1).replace("$", ""));
            String unit = matcher.group(2);
            if (unit != null) {
                if (unit.equals("K")) {
                    realizedProfit7d *= 1000;
                } else if (unit.equals("M")) {
                    realizedProfit7d *= 1000000;
                }
            }
            smartMoneyAnalysis.setRealizedProfit7d(realizedProfit7d);
        }

        matcher = WINRATE_7D_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setWinrate7d(Double.parseDouble(matcher.group(1)));
        }

        matcher = UNREALIZED_PROFITS_PATTERN.matcher(message);
        if (matcher.find()) {
            double unrealizedProfits = Double.parseDouble(matcher.group(3).replace("$", ""));
            String unit = matcher.group(4);
            if (unit != null) {
                if (unit.equals("K")) {
                    unrealizedProfits *= 1000;
                } else if (unit.equals("M")) {
                    unrealizedProfits *= 1000000;
                }
            }
            if (matcher.group(2).equals("+") && unrealizedProfits > 0) {
                unrealizedProfits *= -1;
            }
            smartMoneyAnalysis.setUnrealizedProfits(unrealizedProfits);
        }

        matcher = TOTAL_PROFIT_PATTERN.matcher(message);
        if (matcher.find()) {
            double totalProfit = Double.parseDouble(matcher.group(3).replace("$", ""));
            String unit = matcher.group(4);
            if (unit != null) {
                if (unit.equals("K")) {
                    totalProfit *= 1000;
                } else if (unit.equals("M")) {
                    totalProfit *= 1000000;
                }
            }
            if (matcher.group(2).equals("+") && totalProfit > 0) {
                totalProfit *= -1;
            }
            smartMoneyAnalysis.setTotalProfit(totalProfit);
        }

        matcher = BUYS_SELLS_7D_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setBuys7d(Integer.parseInt(matcher.group(1)));
            smartMoneyAnalysis.setSells7d(Integer.parseInt(matcher.group(2)));
        }

        matcher = AVG_BUY_SUM_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setAvgBuySum(Double.parseDouble(matcher.group(1)));
        }

        matcher = SOL_BALANCE_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setSolBalance(Double.parseDouble(matcher.group(1)));
        }

        matcher = UNIQUE_TOKENS_PATTERN.matcher(message);
        if (matcher.find()) {
            smartMoneyAnalysis.setUniqueTokens(Integer.parseInt(matcher.group(1)));
        }

        return smartMoneyAnalysis;
    }
}