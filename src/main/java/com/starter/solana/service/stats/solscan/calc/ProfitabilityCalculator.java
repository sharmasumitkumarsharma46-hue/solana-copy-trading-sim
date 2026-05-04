package com.starter.solana.service.stats.solscan.calc;

import com.starter.solana.service.comparison.MatchedTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class ProfitabilityCalculator {
    private final TransactionMetricsCalculator metricsCalculator;

    public ProfitabilityCalculator(TransactionMetricsCalculator metricsCalculator) {
        this.metricsCalculator = metricsCalculator;
    }

    public BigDecimal calculateRoi(List<MatchedTransaction> transactions) {
        BigDecimal volume = metricsCalculator.calculateTotalVolume(transactions);
        if (volume.compareTo(BigDecimal.ZERO) == 0)
            return BigDecimal.ZERO;

        BigDecimal pnl = calculatePnl(transactions);
        return pnl.multiply(new BigDecimal("100"))
                .divide(volume, 32, RoundingMode.HALF_UP);
    }

    public BigDecimal calculatePnl(List<MatchedTransaction> transactions) {
        BigDecimal totalBuy = transactions.stream()
                .filter(transaction -> metricsCalculator.isBuyDirection(transaction.getCopyingActivity().getRouters().getToken1(), transaction.getCopyingActivity().getRouters().getToken2()))
                .map(metricsCalculator::getSolAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalSell = transactions.stream()
                .filter(transaction -> !metricsCalculator.isBuyDirection(transaction.getCopyingActivity().getRouters().getToken1(), transaction.getCopyingActivity().getRouters().getToken2()))
                .map(metricsCalculator::getSolAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalSell.subtract(totalBuy);
    }
}