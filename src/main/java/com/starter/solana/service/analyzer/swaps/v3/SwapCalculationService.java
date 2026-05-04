package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.analyzer.swaps.dto.PoolBalanceChanges;
import com.starter.solana.service.analyzer.swaps.dto.SwapCalculations;
import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.TokenHistoricalPriceParams;
import com.starter.solana.service.solscan.response.TokenHistoricalPriceResponse;
import com.starter.solana.service.solscan.response.TokenMetaResponse;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class SwapCalculationService {

    @Value("${solscan.token.sol}")
    private String sol;

    private final SolscanService solscanService;

    public SwapCalculationService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public SwapCalculations calculateSwapMetrics(String tokenAddress, PoolBalanceChanges balances, Long blockTime) {
        BigDecimal solanaPrice = getSolanaPrice(blockTime);

        BigDecimal priceImpactPercentage = calculatePriceImpactPercentage(balances);
        BigDecimal liquidityUsdValue = calculatePoolLiquidityUsdValue(balances, solanaPrice);
        BigDecimal marketCapUsdValue = calculateMarketCapUsdValue(tokenAddress, balances, liquidityUsdValue);
        BigDecimal swapUsdValue = calculateSwapUsdValue(balances, solanaPrice);

        return SwapCalculations.builder()
                .priceImpact(priceImpactPercentage)
                .liquidityPoolValueUsd(liquidityUsdValue)
                .marketCapUsd(marketCapUsdValue)
                .swapValueUsd(swapUsdValue)
                .build();
    }

    private BigDecimal calculatePriceImpactPercentage(PoolBalanceChanges balances) {
        BigDecimal priceBeforeSwap = balances.getPreSol().divide(balances.getPreToken(), 18, RoundingMode.HALF_UP);
        BigDecimal priceAfterSwap = balances.getPostSol().divide(balances.getPostToken(), 18, RoundingMode.HALF_UP);

        return priceAfterSwap.subtract(priceBeforeSwap)
                .divide(priceBeforeSwap, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .abs();
    }

    public BigDecimal calculatePoolLiquidityUsdValue(PoolBalanceChanges balances, BigDecimal solanaPrice) {
        BigDecimal amountOfSol = balances.getPreSol().divide(BigDecimal.TEN.pow(9), 18, RoundingMode.HALF_UP);

        return amountOfSol
                .multiply(solanaPrice)
                .multiply(BigDecimal.TWO);
    }
    
    public BigDecimal calculateMarketCapUsdValue(String tokenAddress, PoolBalanceChanges balances, BigDecimal liquidityUsd) {
        BigDecimal singleSideLiquidityUsd = liquidityUsd.divide(BigDecimal.TWO, 18, RoundingMode.HALF_UP);
        TokenMetaResponse tokenMeta = solscanService.getTokenMeta(tokenAddress);
        BigDecimal percentageInPool = getPercentageInPool(balances, tokenMeta);

        return singleSideLiquidityUsd
                .multiply(BigDecimal.valueOf(100))
                .divide(percentageInPool, 18, RoundingMode.HALF_UP);
    }

    @NotNull
    private static BigDecimal getPercentageInPool(PoolBalanceChanges balances, TokenMetaResponse tokenMeta) {
        BigDecimal supply = new BigDecimal(tokenMeta.getData().getSupply());
        BigDecimal totalSupply = supply.divide(BigDecimal.TEN.pow(tokenMeta.getData().getDecimals()), 18, RoundingMode.HALF_UP);
        BigDecimal tokensInPool = balances.getPreToken().divide(BigDecimal.TEN.pow(balances.getTokenDecimals()), 18, RoundingMode.HALF_UP);

        return tokensInPool
                .divide(totalSupply, 18, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
    }

    public BigDecimal calculateSwapUsdValue(PoolBalanceChanges balance, BigDecimal solanaPrice) {
        BigDecimal solChange = balance.getSolChange().divide(BigDecimal.TEN.pow(9), 18, RoundingMode.HALF_UP);
        return solChange.multiply(solanaPrice).abs();
    }

    public BigDecimal getSolanaPrice(Long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String formattedDate = sdf.format(new Date(timestamp * 1000L));

        TokenHistoricalPriceParams params = TokenHistoricalPriceParams.builder()
                .address(sol)
                .time(List.of(formattedDate))
                .build();

        TokenHistoricalPriceResponse tokenHistoricalPrice = solscanService.getTokenHistoricalPrice(params);
        return tokenHistoricalPrice.getData().getFirst().getPrice();
    }
}