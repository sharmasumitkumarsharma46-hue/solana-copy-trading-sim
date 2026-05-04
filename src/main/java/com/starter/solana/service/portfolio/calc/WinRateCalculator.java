package com.starter.solana.service.portfolio.calc;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WinRateCalculator {
    public double calculateWinRate(List<Double> listOfPnl) {
        if (listOfPnl == null || listOfPnl.isEmpty()) {
            return 0.0;
        }

        long winningTrades = listOfPnl.stream()
                .filter(pnl -> pnl > 0)
                .count();

        return (double) winningTrades / listOfPnl.size() * 100;
    }
}
