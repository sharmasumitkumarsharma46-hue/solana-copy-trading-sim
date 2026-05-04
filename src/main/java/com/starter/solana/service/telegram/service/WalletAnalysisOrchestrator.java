package com.starter.solana.service.telegram.service;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.analyzer.sol.TradingAnalysisDatabaseFilter;
import com.starter.solana.service.history.WalletProcessingTracker;
import com.starter.solana.service.portfolio.PortfolioDatabaseFilter;
import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.rabbitmq.MessageProducer;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class WalletAnalysisOrchestrator {
    private final MessageProducer messageProducer;
    private final TradingAnalysisDatabaseFilter tradingAnalysisDatabaseFilter;
    private final PortfolioDatabaseFilter portfolioDatabaseFilter;
    private final WalletProcessingTracker processingTracker;

    public WalletAnalysisOrchestrator(MessageProducer messageProducer, TradingAnalysisDatabaseFilter tradingAnalysisDatabaseFilter, PortfolioDatabaseFilter portfolioDatabaseFilter, WalletProcessingTracker processingTracker) {
        this.messageProducer = messageProducer;
        this.tradingAnalysisDatabaseFilter = tradingAnalysisDatabaseFilter;
        this.portfolioDatabaseFilter = portfolioDatabaseFilter;
        this.processingTracker = processingTracker;
    }

    public void queueGmgnTelegramAnalysis(String walletAddress,
                                          List<SmartMoneyAnalysisFilterCriteria> filterCriteria) {
        if (processingTracker.wasProcessedRecently(walletAddress)) {
            log.info("Skipping gmgn telegram analysis for wallet {}, analysis is up to date", walletAddress);
            return;
        }

        messageProducer.addToQueueGmgnTelegramAnalysis(walletAddress, filterCriteria);
        processingTracker.trackProcessing(walletAddress);
    }

    public void queueGmgnScraperAnalysis(String walletAddress,
                                          List<WalletPnlDataFilterCriteria> filterCriteria) {
        if (processingTracker.wasProcessedRecently(walletAddress)) {
            log.info("Skipping gmgn scraper analysis for wallet {}, analysis is up to date", walletAddress);
            return;
        }

        messageProducer.addToQueueGmgnScraperAnalysis(walletAddress, filterCriteria);
        processingTracker.trackProcessing(walletAddress);
    }

    public void queueSolAnalysis(String walletAddress) {
        if (processingTracker.wasProcessedRecently(walletAddress)) {
            log.info("Skipping swa analysis for wallet {}, analysis is up to date", walletAddress);
            return;
        }

        messageProducer.addToQueueSolAnalysis(walletAddress);
        processingTracker.trackProcessing(walletAddress);
    }

    public void queuePortfolioApiAnalysis(String walletAddress,
                                          List<PortfolioFilterParams> portfolioFilterParamsList) {
        if (processingTracker.wasProcessedRecently(walletAddress)) {
            log.info("Skipping portfolio analysis for wallet {}, analysis is up to date", walletAddress);
            return;
        }

        messageProducer.addToQueuePortfolioApiAnalysis(walletAddress, portfolioFilterParamsList);
        processingTracker.trackProcessing(walletAddress);
    }
}