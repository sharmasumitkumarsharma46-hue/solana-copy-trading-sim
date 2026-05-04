package com.starter.solana.service.app.processor;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import com.starter.solana.service.telegram.service.WalletAnalysisOrchestrator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
@Slf4j
public class TelegramGmgnAnalysisStrategy implements WalletAnalysisStrategy {
    private final WalletAnalysisOrchestrator orchestrator;

    public TelegramGmgnAnalysisStrategy(WalletAnalysisOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @Override
    public WalletAnalysisType getType() {
        return WalletAnalysisType.TELEGRAM_GMGN;
    }

    @Override
    public void analyze(Collection<String> wallets, List<? extends FilterCriteria> filters) {
        List<SmartMoneyAnalysisFilterCriteria> smartMoneyFilters = filters.stream()
                .filter(SmartMoneyAnalysisFilterCriteria.class::isInstance)
                .map(SmartMoneyAnalysisFilterCriteria.class::cast)
                .toList();

        wallets.forEach(wallet -> {
            try {
                orchestrator.queueGmgnTelegramAnalysis(wallet, smartMoneyFilters);
            } catch (Exception e) {
                log.error("Error processing wallet {} with Telegram GMGN", wallet, e);
            }
        });
    }
}