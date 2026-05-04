package com.starter.solana.service.app.processor;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;

import java.util.Collection;
import java.util.List;

public interface WalletAnalysisStrategy {
    WalletAnalysisType getType();
    void analyze(Collection<String> wallets, List<? extends FilterCriteria> filters);
}