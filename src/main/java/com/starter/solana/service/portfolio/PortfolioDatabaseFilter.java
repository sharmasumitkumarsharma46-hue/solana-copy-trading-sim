package com.starter.solana.service.portfolio;

import com.starter.solana.service.util.MongoIdTimestampExtractor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class PortfolioDatabaseFilter {
    private final PortfolioStatsRepository portfolioStatsRepository;
    private final int daysThreshold;

    public PortfolioDatabaseFilter(PortfolioStatsRepository portfolioStatsRepository,
                                   @Value("${database.days-threshold}") int daysThreshold) {
        this.portfolioStatsRepository = portfolioStatsRepository;
        this.daysThreshold = daysThreshold;
    }

    public boolean shouldAnalyzeWallet(String wallet) {
        LocalDateTime lastAnalysisTime = getLastAnalysisTime(wallet);
        LocalDateTime deadline = LocalDateTime.now().minusDays(daysThreshold);
        return lastAnalysisTime == null || lastAnalysisTime.isBefore(deadline);
    }

    private LocalDateTime getLastAnalysisTime(String wallet) {
        PortfolioProjection analysis = portfolioStatsRepository.findFirstByWalletAddressOrderByIdDesc(wallet);
        return analysis != null ? MongoIdTimestampExtractor.extractTimestamp(analysis.getId()) : null;
    }
}
