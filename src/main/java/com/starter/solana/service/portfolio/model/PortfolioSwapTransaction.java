package com.starter.solana.service.portfolio.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class PortfolioSwapTransaction {
    private final String transactionId;
    private final Long blockNumber;
    private final Long blockTimestampSec;
    private final List<String> platforms;
    private final List<String> sources;
    private final String fromTokenAddress;
    private final String toTokenAddress;
    private final BigDecimal fromTokenAmount;
    private final BigDecimal toTokenAmount;
    private final SwapDirection direction;
    private final double dollarValue;

    public enum SwapDirection {
        SOL_TO_TOKEN,
        TOKEN_TO_SOL,
        TOKEN_TO_TOKEN
    }
}
