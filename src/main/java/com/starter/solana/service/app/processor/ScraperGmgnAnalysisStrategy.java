package com.starter.solana.service.app.processor;

import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import com.starter.solana.service.telegram.service.WalletAnalysisOrchestrator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
@Slf4j
public class ScraperGmgnAnalysisStrategy implements WalletAnalysisStrategy {
    private final WalletAnalysisOrchestrator orchestrator;

    public ScraperGmgnAnalysisStrategy(WalletAnalysisOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @Override
    public WalletAnalysisType getType() {
        return WalletAnalysisType.SCRAPER_GMGN;
    }

    @Override
    public void analyze(Collection<String> wallets, List<? extends FilterCriteria> filters) {
        List<WalletPnlDataFilterCriteria> pnlFilters = filters.stream()
                .filter(WalletPnlDataFilterCriteria.class::isInstance)
                .map(WalletPnlDataFilterCriteria.class::cast)
                .toList();

        wallets.forEach(wallet -> {
            try {
                orchestrator.queueGmgnScraperAnalysis(wallet, pnlFilters);
            } catch (Exception e) {
                log.error("Error processing wallet {} with Scraper GMGN", wallet, e);
            }
        });
    }
}