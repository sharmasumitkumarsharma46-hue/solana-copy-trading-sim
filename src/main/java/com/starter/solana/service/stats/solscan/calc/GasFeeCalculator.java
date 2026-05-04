package com.starter.solana.service.stats.solscan.calc;

import com.starter.solana.service.comparison.MatchedTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class GasFeeCalculator {

    private final TransactionMetricsCalculator metricsCalculator;

    public GasFeeCalculator(TransactionMetricsCalculator metricsCalculator) {
        this.metricsCalculator = metricsCalculator;
    }

    public BigDecimal calculateBuyGasFee(List<MatchedTransaction> transactions, BigDecimal buyFee) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        BigDecimal buyTxFees = transactions.stream()
                .filter(matchedTransaction -> metricsCalculator.isBuyDirection(
                        matchedTransaction.getCopyingActivity().getRouters().getToken1(),
                        matchedTransaction.getCopyingActivity().getRouters().getToken2()))
                .map(matchedTransaction -> buyFee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return buyFee;
    }

    public BigDecimal calculateSellGasFee(List<MatchedTransaction> transactions, BigDecimal sellFee) {
        if (transactions == null || transactions.isEmpty())
            return BigDecimal.ZERO;

        BigDecimal sellTxFees = transactions.stream()
                .filter(matchedTransaction -> !metricsCalculator.isBuyDirection(
                        matchedTransaction.getCopyingActivity().getRouters().getToken1(),
                        matchedTransaction.getCopyingActivity().getRouters().getToken2()))
                .map(matchedTransaction -> sellFee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return sellFee;
    }
}
