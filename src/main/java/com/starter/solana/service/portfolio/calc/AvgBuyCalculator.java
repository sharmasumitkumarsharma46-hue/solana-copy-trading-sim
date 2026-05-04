package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AvgBuyCalculator {
    public double calculateAverageBuy(List<PortfolioSwapTransaction> swaps) {
        return swaps.stream()
                .filter(swap -> swap.getDirection().equals(PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN))
                .mapToDouble(PortfolioSwapTransaction::getDollarValue)
                .average()
                .orElse(0.0);
    }
}
