package com.starter.solana.service.app.processor;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Slf4j
public class WalletProcessor {
    private final Map<WalletAnalysisType, WalletAnalysisStrategy> strategies;

    public WalletProcessor(List<WalletAnalysisStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(WalletAnalysisStrategy::getType, Function.identity()));
    }

    public void processWallets(WalletAnalysisType type,
                               Collection<String> wallets,
                               List<? extends FilterCriteria> filters) {
        WalletAnalysisStrategy strategy = strategies.get(type);
        if (strategy == null)
            throw new UnsupportedOperationException("Unsupported wallet analysis type: " + type);

        strategy.analyze(wallets, filters);
    }
}
