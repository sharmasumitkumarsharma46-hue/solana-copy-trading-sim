package com.starter.solana.service.trading.model;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Data
@Builder
public class Trade {
    private static final int DECIMAL_SCALE = 15;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    private String tokenAddress;
    private List<PortfolioSwapTransaction> entrySwaps;
    private List<PortfolioSwapTransaction> exitSwaps;
    private List<OhlcvData> priceData;

    public BigDecimal getAverageEntryPriceSol() {
        if (entrySwaps.isEmpty())
            return BigDecimal.ZERO;

        return entrySwaps.stream()
                .map(swap -> swap.getFromTokenAmount()
                        .divide(swap.getToTokenAmount(), DECIMAL_SCALE, ROUNDING_MODE))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(entrySwaps.size()), DECIMAL_SCALE, ROUNDING_MODE);
    }

    public BigDecimal getAverageExitPriceSol() {
        if (exitSwaps.isEmpty())
            return BigDecimal.ZERO;

        return exitSwaps.stream()
                .map(swap -> swap.getToTokenAmount()
                        .divide(swap.getFromTokenAmount(), DECIMAL_SCALE, ROUNDING_MODE))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(exitSwaps.size()), DECIMAL_SCALE, ROUNDING_MODE);
    }

    public BigDecimal getAverageEntryPriceUsd() {
        if (entrySwaps.isEmpty())
            return BigDecimal.ZERO;

        return entrySwaps.stream()
                .map(swap -> BigDecimal.valueOf(swap.getDollarValue())
                        .divide(swap.getToTokenAmount(), DECIMAL_SCALE, ROUNDING_MODE))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(entrySwaps.size()), DECIMAL_SCALE, ROUNDING_MODE);
    }


    public BigDecimal getAverageExitPriceUsd() {
        if (exitSwaps.isEmpty())
            return BigDecimal.ZERO;

        return exitSwaps.stream()
                .map(swap -> BigDecimal.valueOf(swap.getDollarValue())
                        .divide(swap.getFromTokenAmount(), DECIMAL_SCALE, ROUNDING_MODE))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(exitSwaps.size()), DECIMAL_SCALE, ROUNDING_MODE);
    }



    public long getEntryTimestamp() {
        return entrySwaps.stream()
                .mapToLong(PortfolioSwapTransaction::getBlockTimestampSec)
                .min()
                .orElse(0);
    }

    public long getExitTimestamp() {
        return exitSwaps.stream()
                .mapToLong(PortfolioSwapTransaction::getBlockTimestampSec)
                .max()
                .orElse(0);
    }
}