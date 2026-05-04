package com.starter.solana.service.stats.solscan.calc;

import com.starter.solana.service.comparison.MatchedTransaction;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class PriceDifferenceCalculator {

    private final TransactionMetricsCalculator metricsCalculator;

    public PriceDifferenceCalculator(TransactionMetricsCalculator metricsCalculator) {
        this.metricsCalculator = metricsCalculator;
    }

    public BigDecimal calculateAveragePriceDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return transactions.stream()
                .map(this::calculatePriceDifferent)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(transactions.size()), 32, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateMaxPriceDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return transactions.stream()
                .map(this::calculatePriceDifferent)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal calculateMinPriceDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return transactions.stream()
                .map(this::calculatePriceDifferent)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal calculateBuyAveragePriceDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        List<MatchedTransaction> buyTransactions = transactions.stream()
                .filter(tx -> metricsCalculator.isBuyDirection(
                        tx.getCopyingActivity().getRouters().getToken1(),
                        tx.getCopyingActivity().getRouters().getToken2()))
                .toList();

        return calculateAveragePriceDifference(buyTransactions);
    }

    public BigDecimal calculateSellAveragePriceDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        List<MatchedTransaction> sellTransactions = transactions.stream()
                .filter(tx -> !metricsCalculator.isBuyDirection(
                        tx.getCopyingActivity().getRouters().getToken1(),
                        tx.getCopyingActivity().getRouters().getToken2()))
                .toList();

        return calculateAveragePriceDifference(sellTransactions);
    }

    public BigDecimal calculateWeightedAveragePriceDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalWeight = BigDecimal.ZERO;
        BigDecimal weightedSum = BigDecimal.ZERO;

        for (MatchedTransaction transaction : transactions) {
            BigDecimal priceDiff = calculatePriceDifferent(transaction);
            BigDecimal weight = metricsCalculator.getSolAmount(transaction);

            weightedSum = weightedSum.add(priceDiff.multiply(weight));
            totalWeight = totalWeight.add(weight);
        }

        return totalWeight.compareTo(BigDecimal.ZERO) > 0
                ? weightedSum.divide(totalWeight, 32, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
    }

    private BigDecimal calculatePriceDifferent(MatchedTransaction matchedTransaction){
        String token1 = matchedTransaction.getCopyingActivity().getRouters().getToken1();
        String token2 = matchedTransaction.getCopyingActivity().getRouters().getToken2();

        boolean isBuyTx = metricsCalculator.isBuyDirection(token1, token2);

        BigDecimal myPrice = calculatePrice(matchedTransaction.getCopyingActivity(), isBuyTx);
        BigDecimal hisPrice = calculatePrice(matchedTransaction.getCopiedActivity(), isBuyTx);

        if (isBuyTx)
            return hisPrice.subtract(myPrice)
                    .divide(hisPrice, 32, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"));
        else
            return myPrice.subtract(hisPrice)
                    .divide(hisPrice, 32, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"));
    }

    private BigDecimal calculatePrice(WalletDefiActivityResponse.ActivityData activityData , boolean isBuyTx) {
        BigDecimal sendAmount = new BigDecimal(activityData.getRouters().getAmount1())
                .divide(new BigDecimal(activityData.getRouters().getToken1_decimals()), 32, RoundingMode.HALF_UP);

        BigDecimal receiveAmount = new BigDecimal(activityData.getRouters().getAmount2())
                .divide(new BigDecimal(activityData.getRouters().getToken2_decimals()), 32, RoundingMode.HALF_UP);

        return isBuyTx
                ? sendAmount.divide(receiveAmount, 32, RoundingMode.HALF_UP)
                : receiveAmount.divide(sendAmount, 32, RoundingMode.HALF_UP);
    }

}