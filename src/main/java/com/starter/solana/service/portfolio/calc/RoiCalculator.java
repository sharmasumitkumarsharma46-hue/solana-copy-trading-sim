package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoiCalculator {
    private final VolumeCalculator volumeCalculator;

    public RoiCalculator(VolumeCalculator volumeCalculator) {
        this.volumeCalculator = volumeCalculator;
    }

    public double calculateNetProfit(List<PortfolioSwapTransaction> defiSwaps) {
        double sellVolume = volumeCalculator.calculateSellVolume(defiSwaps);
        double buyVolume = volumeCalculator.calculateBuyVolume(defiSwaps);
        return sellVolume - buyVolume;
    }

    public double calculateRoi(List<PortfolioSwapTransaction> defiSwaps) {
        double buyVolume = volumeCalculator.calculateBuyVolume(defiSwaps);
        double netProfit = calculateNetProfit(defiSwaps);
        return netProfit / buyVolume;
    }

}
