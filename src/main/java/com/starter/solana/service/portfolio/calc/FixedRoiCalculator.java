package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class FixedRoiCalculator {
    private static final double FIXED_BUY_AMOUNT = 100.0;

    private static double calculateFixedTokenAmount(PortfolioSwapTransaction buy) {
        return (FIXED_BUY_AMOUNT / buy.getDollarValue()) * buy.getToTokenAmount().doubleValue();
    }

    public double calculateFixedRoi(Map<String, List<PortfolioSwapTransaction>> groupedAllSwapsByToken) {
        if (groupedAllSwapsByToken == null || groupedAllSwapsByToken.isEmpty()) {
            return 0.0;
        }

        RoiAccumulator accumulator = new RoiAccumulator(0.0, 0.0);

        for (List<PortfolioSwapTransaction> transactions : groupedAllSwapsByToken.values()) {
            List<PortfolioSwapTransaction> sortedTransactions = transactions.stream()
                    .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
                    .toList();

            accumulator = processTokenTransactions(sortedTransactions, accumulator);
        }

        return accumulator.calculateRoi();
    }

    private List<PortfolioSwapTransaction> mergeAndSortTransactions(List<PortfolioSwapTransaction> buys, List<PortfolioSwapTransaction> sells) {
        List<PortfolioSwapTransaction> allTransactions = new ArrayList<>();
        allTransactions.addAll(buys);
        allTransactions.addAll(sells);
        allTransactions.sort(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec));
        return allTransactions;
    }

    private RoiAccumulator processTokenTransactions(List<PortfolioSwapTransaction> sortedTransactions, RoiAccumulator accumulator) {
        TokenBalance balance = new TokenBalance(0.0, 0.0);

        for (PortfolioSwapTransaction transaction : sortedTransactions) {
            if (transaction.getDirection() == PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN) {
                balance = balance.addBuy(transaction);
                accumulator = accumulator.addBuy();
            } else {
                SellResult sellResult = balance.processSell(transaction);
                balance = sellResult.newBalance();
                accumulator = accumulator.addSell(sellResult.fixedSellValue());
            }
        }

        return accumulator;
    }

    private record TokenBalance(double originalBalance, double fixedBalance) {
        public TokenBalance addBuy(PortfolioSwapTransaction buy) {
            double newOriginalBalance = originalBalance + buy.getToTokenAmount().doubleValue();
            double newFixedBalance = fixedBalance + calculateFixedTokenAmount(buy);
            return new TokenBalance(newOriginalBalance, newFixedBalance);
        }

        public SellResult processSell(PortfolioSwapTransaction sell) {
            if (originalBalance <= 0) {
                return new SellResult(this, 0.0);
            }

            double sellProportion = calculateSellProportion(sell);
            double fixedSellAmount = fixedBalance * sellProportion;
            double fixedSellValue = calculateFixedSellValue(sell, fixedSellAmount);

            return new SellResult(
                    new TokenBalance(
                            originalBalance - sell.getFromTokenAmount().doubleValue(),
                            fixedBalance - fixedSellAmount
                    ),
                    fixedSellValue
            );
        }

        private double calculateSellProportion(PortfolioSwapTransaction sell) {
            return Math.min(1.0, sell.getFromTokenAmount().doubleValue() / originalBalance);
        }

        private double calculateFixedSellValue(PortfolioSwapTransaction sell, double fixedSellAmount) {
            double tokenPrice = sell.getDollarValue() / sell.getFromTokenAmount().doubleValue();
            return fixedSellAmount * tokenPrice;
        }
    }

    private record SellResult(TokenBalance newBalance, double fixedSellValue) {}

    private record RoiAccumulator(double totalFixedBuyVolume, double totalFixedSellVolume) {
        public RoiAccumulator addBuy() {
            return new RoiAccumulator(totalFixedBuyVolume + FIXED_BUY_AMOUNT, totalFixedSellVolume);
        }

        public RoiAccumulator addSell(double sellValue) {
            return new RoiAccumulator(totalFixedBuyVolume, totalFixedSellVolume + sellValue);
        }

        public double calculateRoi() {
            if (totalFixedBuyVolume == 0) return 0.0;
            double fixedNetProfit = totalFixedSellVolume - totalFixedBuyVolume;
            return fixedNetProfit / totalFixedBuyVolume;
        }
    }


}