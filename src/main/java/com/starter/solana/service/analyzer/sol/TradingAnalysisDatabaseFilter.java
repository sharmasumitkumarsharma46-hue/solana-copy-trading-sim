package com.starter.solana.service.analyzer.sol;

import com.starter.solana.service.util.MongoIdTimestampExtractor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class TradingAnalysisDatabaseFilter {
    private final TradingAnalysisRepository tradingAnalysisRepository;
    private final int daysThreshold;

    public TradingAnalysisDatabaseFilter(TradingAnalysisRepository tradingAnalysisRepository,
                                         @Value("${database.days-threshold}") int daysThreshold) {
        this.tradingAnalysisRepository = tradingAnalysisRepository;
        this.daysThreshold = daysThreshold;
    }

    public boolean shouldAnalyzeWallet(String wallet) {
        LocalDateTime lastAnalysisTime = getLastAnalysisTime(wallet);
        LocalDateTime deadline = LocalDateTime.now().minusDays(daysThreshold);
        return lastAnalysisTime == null || lastAnalysisTime.isBefore(deadline);
    }

    private LocalDateTime getLastAnalysisTime(String wallet) {
        TradingAnalysisProjection analysis = tradingAnalysisRepository.findFirstByWalletAddressOrderByIdDesc(wallet);
        return analysis != null ? MongoIdTimestampExtractor.extractTimestamp(analysis.getId()) : null;
    }

}
