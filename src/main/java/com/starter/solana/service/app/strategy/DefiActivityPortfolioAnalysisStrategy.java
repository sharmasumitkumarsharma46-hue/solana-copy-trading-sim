package com.starter.solana.service.app.strategy;

import com.starter.solana.service.app.collector.DataSource;
import com.starter.solana.service.app.collector.TokenDataCollector;
import com.starter.solana.service.app.processor.WalletAnalysisType;
import com.starter.solana.service.app.processor.WalletProcessor;
import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;
import com.starter.solana.service.app.request.DefiActivityPortfolioAnalysisRequest;
import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import com.starter.solana.service.solscan.response.TokenDefiActivityResponse;
import com.starter.solana.service.solscan.service.TokenDefiActivityService;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@Slf4j
public class DefiActivityPortfolioAnalysisStrategy implements AnalysisStrategy {
    private final TokenDataCollector tokenDataCollector;
    private final WalletProcessor walletProcessor;
    private final TokenDefiActivityService tokenDefiActivityService;

    private static final long ONE_HOUR_IN_SEC = 3600;
    private static final long FIVE_MINUTES_IN_SEC = 300;

    public DefiActivityPortfolioAnalysisStrategy(TokenDataCollector tokenDataCollector, WalletProcessor walletProcessor, TokenDefiActivityService tokenDefiActivityService) {
        this.tokenDataCollector = tokenDataCollector;
        this.walletProcessor = walletProcessor;
        this.tokenDefiActivityService = tokenDefiActivityService;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.DEFI_ACTIVITY_PORTFOLIO;
    }

    @Override
    public void execute(AnalysisRequest request) {
        if (!(request instanceof DefiActivityPortfolioAnalysisRequest defiActivityPortfolioAnalysisRequest))
            throw new IllegalArgumentException("Invalid request type for " + getType() + " analysis");

        processTokenActivity(defiActivityPortfolioAnalysisRequest.getPortfolioFilterParamsList());
    }

    private void processTokenActivity(List<PortfolioFilterParams> filters) {
        List<String> tokenAddresses = tokenDataCollector.collectFromSource(DataSource.GMGN_PUMP_FUN_COMPLETED);

        long timestampTo = Instant.now().getEpochSecond();
        long timestampFrom = timestampTo - ONE_HOUR_IN_SEC - FIVE_MINUTES_IN_SEC;

        List<List<String>> listOfWallets = tokenAddresses.parallelStream()
                .map(tokenAddress -> getActivityData(tokenAddress, timestampFrom, timestampTo))
                .map(DefiActivityPortfolioAnalysisStrategy::getWalletsFromTokenActivity)
                .toList();

        try {
            List<String> wallets = listOfWallets.stream()
                    .flatMap(List::stream)
                    .distinct()
                    .toList();

            log.info("Extracted summary {} unique wallet addresses from defi activity", wallets.size());
            walletProcessor.processWallets(WalletAnalysisType.PORTFOLIO, wallets, filters);
        }
        catch (Exception e) {
            log.error("Error processing token activities", e);
            throw new RuntimeException("Failed to process token activities", e);
        }
    }

    private List<TokenDefiActivityResponse.ActivityData> getActivityData(String tokenAddress, long from, long to) {
        int maxRetries = 3;
        int currentAttempt = 0;
        while (currentAttempt < maxRetries) {
            try {
                return tokenDefiActivityService.getTokenDefiSwapActivity(tokenAddress, from, to);
            } catch (Exception e) {
                currentAttempt++;
                if (currentAttempt == maxRetries) {
                    throw e;
                }
                try {
                    Thread.sleep(1000L * currentAttempt);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(ie);
                }
            }
        }
        throw new RuntimeException("Failed after " + maxRetries + " attempts");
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