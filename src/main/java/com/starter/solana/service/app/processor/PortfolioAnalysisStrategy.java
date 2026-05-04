package com.starter.solana.service.app.processor;

import com.starter.solana.service.history.WalletProcessingTracker;
import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.rabbitmq.MessageProducer;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class PortfolioAnalysisStrategy implements WalletAnalysisStrategy {

    private final WalletProcessingTracker processingTracker;
    private final MessageProducer messageProducer;

    @Override
    public WalletAnalysisType getType() {
        return WalletAnalysisType.PORTFOLIO;
    }

    @Override
    public void analyze(Collection<String> wallets, List<? extends FilterCriteria> filters) {
        List<PortfolioFilterParams> portfolioFilters = filters.stream()
                .filter(PortfolioFilterParams.class::isInstance)
                .map(PortfolioFilterParams.class::cast)
                .toList();

        List<String> walletsToProcess = wallets.parallelStream()
                .filter(walletAddress -> !processingTracker.wasProcessedRecently(walletAddress))
                .toList();

        log.info("Processing portfolio analysis for {} wallets", walletsToProcess.size());

        walletsToProcess.parallelStream()
                .forEach(walletAddress -> {
                    messageProducer.addToQueuePortfolioApiAnalysis(walletAddress, portfolioFilters);
                    processingTracker.trackProcessing(walletAddress);
                });

        log.info("Portfolio analysis completed!");
    }

}