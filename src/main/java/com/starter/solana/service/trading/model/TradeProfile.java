package com.starter.solana.service.trading.model;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class TradeProfile {
    private int numberOfTrades;
    private double expectedRoi;
    private double takeProfit;
    private double stopLoss;
    private double estimatedWinRate;
    private double riskRewardRatio;
    private RiskLevel riskLevel;
    private double expectedValue;

    public enum RiskLevel {
        ULTRA_CONSERVATIVE,
        CONSERVATIVE,
        MODERATE,
        AGGRESSIVE,
        ULTRA_AGGRESSIVE
    }
}
