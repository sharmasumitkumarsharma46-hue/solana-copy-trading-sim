package com.starter.solana.service.app.strategy;

import com.starter.solana.service.app.processor.WalletAnalysisType;
import com.starter.solana.service.app.processor.WalletProcessor;
import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;
import com.starter.solana.service.app.request.ExternalWalletsScraperAnalysisRequest;
import com.starter.solana.service.app.request.ExternalWalletsTelegramAnalysisRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ExternalWalletsScraperAnalysisStrategy implements AnalysisStrategy {
    private final WalletProcessor walletProcessor;

    public ExternalWalletsScraperAnalysisStrategy(WalletProcessor walletProcessor) {
        this.walletProcessor = walletProcessor;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.EXTERNAL_WALLETS_SCRAPER;
    }

    @Override
    public void execute(AnalysisRequest request) {
        if (!(request instanceof ExternalWalletsScraperAnalysisRequest walletsRequest)) {
            throw new IllegalArgumentException("Invalid request type for " + getType() + " analysis");
        }

        walletProcessor.processWallets(
                WalletAnalysisType.SCRAPER_GMGN,
                walletsRequest.getWallets(),
                walletsRequest.getWalletPnlDataFilterCriteriaList()
        );
    }
}