package com.starter.solana.service.analyzer.gmgn;

import com.starter.solana.service.telegram.service.GmgnWalletAnalyzer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SmartMoneyAnalysisService {
    private final GmgnWalletAnalyzer gmgnWalletAnalyzer;

    public SmartMoneyAnalysisService(GmgnWalletAnalyzer gmgnWalletAnalyzer) {
        this.gmgnWalletAnalyzer = gmgnWalletAnalyzer;
    }

    public boolean isMatchesCriteria(String walletAddress, List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList) throws Exception {
        SmartMoneyAnalysis smartMoneyAnalysis = performAnalysis(walletAddress);
        boolean matchesCriteria = matchesAnyCriteria(smartMoneyAnalysis, smartMoneyAnalysisFilterCriteriaList); //git
        log.info("Wallet {} matches criteria on gmgn: {}", walletAddress, matchesCriteria);
        return matchesCriteria;
    }

    private SmartMoneyAnalysis performAnalysis(String walletAddress) throws Exception {
        String result = gmgnWalletAnalyzer.analyze(walletAddress);
        return SmartMoneyAnalysisParser.parse(result); //git
    }

    private boolean matchesAnyCriteria(SmartMoneyAnalysis analysis, List<SmartMoneyAnalysisFilterCriteria> criteriaList) {
        return criteriaList.stream()
                .anyMatch(criteria -> SmartMoneyAnalysisFilter.matchesCriteria(analysis, criteria));
    }
}
