package com.starter.solana.service.app.strategy;

import com.starter.solana.service.solscan.service.TokenDefiActivityService;
import com.starter.solana.service.app.collector.DataSource;
import com.starter.solana.service.app.collector.TokenDataCollector;
import com.starter.solana.service.app.processor.WalletAnalysisType;
import com.starter.solana.service.app.processor.WalletProcessor;
import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;
import com.starter.solana.service.app.request.DefiActivityScraperAnalysisRequest;
import com.starter.solana.service.solscan.response.TokenDefiActivityResponse;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class DefiActivityScraperAnalysisStrategy implements AnalysisStrategy {
    private final TokenDataCollector tokenDataCollector;
    private final WalletProcessor walletProcessor;
    private final TokenDefiActivityService tokenDefiActivityService;

    private static final long ONE_HOUR_IN_SEC = 3600;
    private static final long FIVE_MINUTES_IN_SEC = 300;

    public DefiActivityScraperAnalysisStrategy(TokenDataCollector tokenDataCollector, WalletProcessor walletProcessor, TokenDefiActivityService tokenDefiActivityService) {
        this.tokenDataCollector = tokenDataCollector;
        this.walletProcessor = walletProcessor;
        this.tokenDefiActivityService = tokenDefiActivityService;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.DEFI_ACTIVITY_SCRAPER;
    }

    @Override
    public void execute(AnalysisRequest request) {
        if (!(request instanceof DefiActivityScraperAnalysisRequest defiActivityScraperAnalysisRequest))
            throw new IllegalArgumentException("Invalid request type for " + getType() + " analysis");

        List<String> tokenAddresses = tokenDataCollector.collectFromSource(DataSource.GMGN_PUMP_FUN_COMPLETED);

        long timestampTo = System.currentTimeMillis() / 1000;
        long timestampFrom = timestampTo - ONE_HOUR_IN_SEC - FIVE_MINUTES_IN_SEC;

        List<String> wallets = tokenAddresses.stream()
                .map(tokenAddress -> tokenDefiActivityService.getTokenDefiSwapActivity(tokenAddress, timestampFrom, timestampTo))
                .map(DefiActivityScraperAnalysisStrategy::getWalletsFromTokenActivity)
                .flatMap(List::stream)
                .toList();

        walletProcessor.processWallets(WalletAnalysisType.SCRAPER_GMGN, wallets, defiActivityScraperAnalysisRequest.getWalletPnlDataFilterCriteriaList());
    }

    @NotNull
    private static List<String> getWalletsFromTokenActivity(List<TokenDefiActivityResponse.ActivityData> tokenDefiActivity) {
        List<String> wallets = tokenDefiActivity.stream()
                .map(TokenDefiActivityResponse.ActivityData::getFrom_address)
                .distinct()
                .toList();

        log.info("Extracted {} unique wallet addresses from defi activity", wallets.size());
        return wallets;
    }

}