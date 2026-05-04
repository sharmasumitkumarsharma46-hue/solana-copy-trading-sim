package com.starter.solana.service.stats.solscan.calc;

import com.starter.solana.service.comparison.MatchedTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class BlockDifferenceCalculator {
    private final TransactionMetricsCalculator metricsCalculator;

    public BlockDifferenceCalculator(TransactionMetricsCalculator metricsCalculator) {
        this.metricsCalculator = metricsCalculator;
    }

    public BigDecimal calculateAverageBlockDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        BigDecimal totalDifference = transactions.stream()
                .map(this::calculateBlockDifference)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalDifference.divide(BigDecimal.valueOf(transactions.size()), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateMaxBlockDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        return transactions.stream()
                .map(this::calculateBlockDifference)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal calculateMinBlockDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        return transactions.stream()
                .map(this::calculateBlockDifference)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal calculateBuyAverageBlockDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        List<MatchedTransaction> buyTransactions = transactions.stream()
                .filter(tx -> metricsCalculator.isBuyDirection(
                        tx.getCopyingActivity().getRouters().getToken1(),
                        tx.getCopyingActivity().getRouters().getToken2()))
                .toList();

        return calculateAverageBlockDifference(buyTransactions);
    }

    public BigDecimal calculateSellAverageBlockDifference(List<MatchedTransaction> transactions) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        List<MatchedTransaction> sellTransactions = transactions.stream()
                .filter(tx -> !metricsCalculator.isBuyDirection(
                        tx.getCopyingActivity().getRouters().getToken1(),
                        tx.getCopyingActivity().getRouters().getToken2()))
                .toList();

        return calculateAverageBlockDifference(sellTransactions);
    }

    private BigDecimal calculateBlockDifference(MatchedTransaction transaction) {
        long copiedBlock = transaction.getCopiedActivity().getBlock_id();
        long copyingBlock = transaction.getCopyingActivity().getBlock_id();
        return BigDecimal.valueOf(Math.abs(copyingBlock - copiedBlock));
    }
}