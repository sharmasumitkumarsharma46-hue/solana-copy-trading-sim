package com.starter.solana.service.analyzer.sol;

import com.starter.solana.service.telegram.service.SolWalletAnalyzer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TradingAnalysisService {

    private final TradingAnalysisRepository tradingAnalysisRepository;
    private final SolWalletAnalyzer solWalletAnalyzer;


    public TradingAnalysisService(TradingAnalysisRepository tradingAnalysisRepository, SolWalletAnalyzer solWalletAnalyzer) {
        this.tradingAnalysisRepository = tradingAnalysisRepository;
        this.solWalletAnalyzer = solWalletAnalyzer;
    }

    public TradingAnalysis analyzeWallet(String walletAddress) throws Exception {
        String analyseResult = solWalletAnalyzer.analyze(walletAddress);
        TradingAnalysis tradingAnalysis = TradingAnalysisParser.parseTradingAnalysis(analyseResult);
        log.info("Analyzed: {} by sol bot", walletAddress);
        return tradingAnalysis;
    }

    public TradingAnalysis saveTradingAnalysis(TradingAnalysis tradingAnalysis) {
        String walletAddress = tradingAnalysis.getWalletAddress();
        TradingAnalysis existingAnalysis = tradingAnalysisRepository.findByWalletAddress(walletAddress);

        if (existingAnalysis != null) {
            log.info("Deleting existing analysis for wallet: {}", walletAddress);
            tradingAnalysisRepository.delete(existingAnalysis);
        }

        TradingAnalysis save = tradingAnalysisRepository.save(tradingAnalysis);
        log.info("Saved analysis for wallet: {}", walletAddress);
        return save;
    }

}
