package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.dto.DrawdownStats;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DrawdownCalculator {

    public DrawdownStats calculateDrawdown(List<Double> pnl) {
        double maxDrawdown = 0.0;
        double currentDrawdown = 0.0;
        int currentStreak = 0;
        int streakLength = 0;

        for (Double value : pnl) {
            if (value < 0.0) {
                currentDrawdown += Math.abs(value);
                currentStreak++;

                if (currentDrawdown > maxDrawdown) {
                    maxDrawdown = currentDrawdown;
                    streakLength = currentStreak;
                }
            } else {
                currentDrawdown = 0.0;
                currentStreak = 0;
            }
        }

        return new DrawdownStats(maxDrawdown, streakLength);
    }

}
