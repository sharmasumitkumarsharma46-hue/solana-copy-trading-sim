package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VolumeCalculator {
    public double calculateBuyVolume(List<PortfolioSwapTransaction> defiSwapActivity) {
        return defiSwapActivity.stream()
                .filter(activityData -> activityData.getDirection().equals(PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN))
                .map(PortfolioSwapTransaction::getDollarValue)
                .reduce(0.0, Double::sum);
    }

    public double calculateSellVolume(List<PortfolioSwapTransaction> defiSwapActivity) {
        return defiSwapActivity.stream()
                .filter(activityData -> activityData.getDirection().equals(PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL))
                .map(PortfolioSwapTransaction::getDollarValue)
                .reduce(0.0, Double::sum);
    }

    public double calculateOverallVolume(List<PortfolioSwapTransaction> defiSwapActivity) {
        return defiSwapActivity.stream()
                .map(PortfolioSwapTransaction::getDollarValue)
                .reduce(0.0, Double::sum);
    }
}
