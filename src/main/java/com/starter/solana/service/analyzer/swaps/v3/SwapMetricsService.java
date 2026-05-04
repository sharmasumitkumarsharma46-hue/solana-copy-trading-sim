package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.analyzer.swaps.dto.SwapMetrics;
import com.starter.solana.service.analyzer.swaps.dto.PoolBalanceChanges;
import com.starter.solana.service.analyzer.swaps.dto.SwapCalculations;
import com.starter.solana.service.analyzer.swaps.dto.TokenPair;
import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import com.starter.solana.service.solscan.response.TransactionActionsResponse;
import com.starter.solana.service.solscan.response.TransactionDetailsResponse;
import com.starter.solana.service.solscan.service.WalletDefiActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
public class SwapMetricsService {
    private final SolscanService solscanService;
    private final WalletDefiActivityService walletDefiActivityService;
    private final LiquidityPoolService liquidityPoolService;
    private final SwapCalculationService swapCalculationService;
    private final TokenService tokenService;
    private final TipService tipService;

    public SwapMetricsService(SolscanService solscanService, WalletDefiActivityService walletDefiActivityService, LiquidityPoolService liquidityPoolService, SwapCalculationService swapCalculationService, TokenService tokenService, TipService tipService) {
        this.solscanService = solscanService;
        this.walletDefiActivityService = walletDefiActivityService;
        this.liquidityPoolService = liquidityPoolService;
        this.swapCalculationService = swapCalculationService;
        this.tokenService = tokenService;
        this.tipService = tipService;
    }

    public List<SwapMetrics> getTxsDetailsWithoutLiquidityPool(String walletAddress, int limit) {
        List<WalletDefiActivityResponse.ActivityData> txsActivities = walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, limit);
        return txsActivities.stream()
                .map(tx -> {
                    try {
                        return processTransactionWithoutLiquidity(tx);
                    } catch (Exception e) {
                        log.warn("Failed to process transaction {}: {}", tx.getTrans_id(), e.getMessage(), e);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .toList();
    }

    private SwapMetrics processTransactionWithoutLiquidity(WalletDefiActivityResponse.ActivityData txActivity) {
        String txHash = txActivity.getTrans_id();
        TransactionDetailsResponse txDetails = solscanService.getTxDetails(txHash);

        TokenPair tokens = tokenService.fetchTokensFromRoutes(txActivity);

        PoolBalanceChanges poolBalanceChanges = PoolBalanceChanges.builder()
                .preSol(BigDecimal.ONE)
                .postSol(BigDecimal.ONE)
                .solChange(BigDecimal.ONE)
                .preToken(BigDecimal.ONE)
                .postToken(BigDecimal.ONE)
                .tokenChange(BigDecimal.ONE)
                .tokenDecimals(0)
                .build();

        SwapCalculations calculations = swapCalculationService.calculateSwapMetrics(tokens.getNormalToken(), poolBalanceChanges, txDetails.getData().getBlockTime());

        BigDecimal tip = tipService.findTip(txDetails.getData());

        return buildSwapMetrics(txActivity, txDetails, calculations, tokens, tip);
    }


    public List<SwapMetrics> getTxsDetails(String walletAddress, int limit) {
        List<WalletDefiActivityResponse.ActivityData> txsActivities = walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, limit);
        return txsActivities.stream()
                .map(tx -> {
                    try {
                        return processTransaction(tx);
                    } catch (Exception e) {
                        log.warn("Failed to process transaction {}: {}", tx.getTrans_id(), e.getMessage(), e);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public SwapMetrics processTransaction(String txHash){
        List<String> activities = List.of("ACTIVITY_TOKEN_SWAP", "ACTIVITY_AGG_TOKEN_SWAP");

        TransactionActionsResponse txActions = solscanService.getTxActions(txHash);
        TransactionActionsResponse.Activity swapActivity = txActions.getData().getActivities().stream()
                .filter(activity -> activities.contains(activity.getActivityType()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No swap activity found in transaction"));

        TransactionDetailsResponse txDetails = solscanService.getTxDetails(txHash);

        TokenPair tokens = tokenService.fetchTokensFromRoutes(swapActivity);
        String liquidityPool = liquidityPoolService.findTradedLiquidityPool(tokens, txDetails.getData());

        PoolBalanceChanges poolBalances = liquidityPoolService.extractPoolBalances(txDetails, liquidityPool);

        SwapCalculations calculations = swapCalculationService.calculateSwapMetrics(tokens.getNormalToken(), poolBalances, txDetails.getData().getBlockTime());

        BigDecimal tip = tipService.findTip(txDetails.getData());

        return buildSwapMetrics(swapActivity, txDetails, calculations, tokens, tip);
    }

    private SwapMetrics processTransaction(WalletDefiActivityResponse.ActivityData txActivity) {
        String txHash = txActivity.getTrans_id();
        TransactionDetailsResponse txDetails = solscanService.getTxDetails(txHash);

        TokenPair tokens = tokenService.fetchTokensFromRoutes(txActivity);
        String liquidityPool = liquidityPoolService.findTradedLiquidityPool(tokens, txDetails.getData());

        PoolBalanceChanges poolBalances = liquidityPoolService.extractPoolBalances(txDetails, liquidityPool);
        
        SwapCalculations calculations = swapCalculationService.calculateSwapMetrics(tokens.getNormalToken(), poolBalances, txDetails.getData().getBlockTime());

        BigDecimal tip = tipService.findTip(txDetails.getData());

        return buildSwapMetrics(txActivity, txDetails, calculations, tokens, tip);
    }

    private SwapMetrics buildSwapMetrics(WalletDefiActivityResponse.ActivityData txActivity,
                                         TransactionDetailsResponse txDetails,
                                         SwapCalculations calculations,
                                         TokenPair tokens,
                                         BigDecimal tip) {
        BigDecimal fee = new BigDecimal(txDetails.getData().getFee()).divide(BigDecimal.TEN.pow(9), 18, RoundingMode.HALF_UP);

        return SwapMetrics.builder()
                .txHash(txActivity.getTrans_id())
                .blockNumber(txDetails.getData().getBlockId())
                .timeStamp(txDetails.getData().getBlockTime())
                .ticket(txDetails.getMetadata().getTokens().get(tokens.getNormalToken()).getTokenSymbol())
                .isBuy(tokenService.isBuy(txActivity))
                .swapDollarValue(calculations.getSwapValueUsd().doubleValue())
                .txFee(fee.doubleValue())
                .txTip(tip.doubleValue())
                .summaryFee(fee.add(tip).doubleValue())
                .priceImpactPercentage(calculations.getPriceImpact().doubleValue())
                .liquidityDollarValue(calculations.getLiquidityPoolValueUsd().doubleValue())
                .marketCapDollarValue(calculations.getMarketCapUsd().doubleValue())
                .build();
    }


    private SwapMetrics buildSwapMetrics(TransactionActionsResponse.Activity txActivity,
                                         TransactionDetailsResponse txDetails,
                                         SwapCalculations calculations,
                                         TokenPair tokens,
                                         BigDecimal tip) {
        BigDecimal fee = new BigDecimal(txDetails.getData().getFee()).divide(BigDecimal.TEN.pow(9), 18, RoundingMode.HALF_UP);

        return SwapMetrics.builder()
                .txHash(txDetails.getData().getTxHash())
                .blockNumber(txDetails.getData().getBlockId())
                .timeStamp(txDetails.getData().getBlockTime())
                .ticket(txDetails.getMetadata().getTokens().get(tokens.getNormalToken()).getTokenSymbol())
                .isBuy(tokenService.isBuy(txActivity))
                .swapDollarValue(calculations.getSwapValueUsd().doubleValue())
                .txFee(fee.doubleValue())
                .txTip(tip.doubleValue())
                .summaryFee(fee.add(tip).doubleValue())
                .priceImpactPercentage(calculations.getPriceImpact().doubleValue())
                .liquidityDollarValue(calculations.getLiquidityPoolValueUsd().doubleValue())
                .marketCapDollarValue(calculations.getMarketCapUsd().doubleValue())
                .build();
    }


}