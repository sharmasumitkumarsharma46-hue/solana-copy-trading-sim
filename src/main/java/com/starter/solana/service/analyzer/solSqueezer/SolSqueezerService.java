package com.starter.solana.service.analyzer.solSqueezer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SolSqueezerService {
    public boolean isMatchesCriteria(SolSqueezerAnalysis analysis, List<SolSqueezerAnalysisFilterCriteria> filterCriteriaList) {
        boolean matchesCriteria = matchesAnyCriteria(analysis, filterCriteriaList);
        log.info("Wallet {} matches criteria on gmgn: {}", analysis.getWalletAddress(), matchesCriteria);
        return matchesCriteria;
    }

    private boolean matchesAnyCriteria(SolSqueezerAnalysis analysis, List<SolSqueezerAnalysisFilterCriteria> criteriaList) {
        return criteriaList.stream()
                .anyMatch(criteria -> SolSqueezerAnalysisFilter.matchesCriteria(analysis, criteria));
    }
}