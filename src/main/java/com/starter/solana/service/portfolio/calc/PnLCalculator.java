package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class PnLCalculator {
    public List<Double> calculatePnLList(Map<String, List<PortfolioSwapTransaction>> groupedTrades) {
        return groupedTrades.values().stream()
                .map(this::calculateTokenPnL)
                .collect(Collectors.toList());
    }

    private Double calculateTokenPnL(List<PortfolioSwapTransaction> swaps) {
        double buyVol = swaps.stream()
                .filter(swap -> swap.getDirection().equals(PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN))
                .mapToDouble(PortfolioSwapTransaction::getDollarValue)
                .sum();

        double sellVol = swaps.stream()
                .filter(swap -> swap.getDirection().equals(PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL))
                .mapToDouble(PortfolioSwapTransaction::getDollarValue)
                .sum();

        return sellVol - buyVol;
    }
}