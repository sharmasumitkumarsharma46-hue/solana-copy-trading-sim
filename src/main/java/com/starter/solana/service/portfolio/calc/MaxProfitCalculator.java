package com.starter.solana.service.portfolio.calc;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MaxProfitCalculator {
    public double calculateMaxProfit(List<Double> listOfPnl) {
        return listOfPnl.stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(0.0);
    }
}
