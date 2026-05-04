package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class FixedRoiCalculatorTest {

    @Test
    public void check(){

    }

    private static List<PortfolioSwapTransaction> createTestSwaps() {
        List<PortfolioSwapTransaction> swaps = new ArrayList<>();

        // Token testowy - symulacja handlu gdzie cena ronie
        String tokenAddress = "TOKEN1";

        // Buy 1: Kupujemy 1000 tokenw po $0.5 kady (total $500)
        swaps.add(PortfolioSwapTransaction.builder()
                .transactionId("tx1")
                .blockNumber(1000L)
                .blockTimestampSec(1000L)
                .platforms(List.of("platform1"))
                .sources(List.of("source1"))
                .fromTokenAddress("SOL")
                .toTokenAddress(tokenAddress)
                .fromTokenAmount(new BigDecimal("500"))  // 500 SOL
                .toTokenAmount(new BigDecimal("1000"))   // dostajemy 1000 tokenw
                .direction(PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN)
                .dollarValue(500.0)                      // warto $500
                .build());

        // Buy 2: Kupujemy 200 tokenw po $1.5 kady (total $300)
        swaps.add(PortfolioSwapTransaction.builder()
                .transactionId("tx2")
                .blockNumber(2000L)
                .blockTimestampSec(2000L)
                .platforms(List.of("platform1"))
                .sources(List.of("source1"))
                .fromTokenAddress("SOL")
                .toTokenAddress(tokenAddress)
                .fromTokenAmount(new BigDecimal("300"))  // 300 SOL
                .toTokenAmount(new BigDecimal("200"))    // dostajemy 200 tokenw
                .direction(PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN)
                .dollarValue(300.0)                      // warto $300
                .build());

        // Sell 1: Sprzedajemy 800 tokenw po $2 kady (total $1600)
        swaps.add(PortfolioSwapTransaction.builder()
                .transactionId("tx3")
                .blockNumber(3000L)
                .blockTimestampSec(3000L)
                .platforms(List.of("platform1"))
                .sources(List.of("source1"))
                .fromTokenAddress(tokenAddress)
                .toTokenAddress("SOL")
                .fromTokenAmount(new BigDecimal("800"))  // sprzedajemy 800 tokenw
                .toTokenAmount(new BigDecimal("1600"))   // dostajemy 1600 SOL
                .direction(PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL)
                .dollarValue(1600.0)                     // warto $1600
                .build());

        // Sell 2: Sprzedajemy pozostae 400 tokenw po $3 kady (total $1200)
        swaps.add(PortfolioSwapTransaction.builder()
                .transactionId("tx4")
                .blockNumber(4000L)
                .blockTimestampSec(4000L)
                .platforms(List.of("platform1"))
                .sources(List.of("source1"))
                .fromTokenAddress(tokenAddress)
                .toTokenAddress("SOL")
                .fromTokenAmount(new BigDecimal("400"))  // sprzedajemy 400 tokenw
                .toTokenAmount(new BigDecimal("1200"))   // dostajemy 1200 SOL
                .direction(PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL)
                .dollarValue(1200.0)                     // warto $1200
                .build());

        return swaps;
    }
}