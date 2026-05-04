package com.starter.solana.service.portfolio;

import com.starter.solana.service.analyzer.sol.TradingAnalysis;
import com.starter.solana.service.analyzer.sol.TradingAnalysisProjection;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PortfolioStatsRepository extends MongoRepository<PortfolioStats, String> {
    PortfolioStats findByWalletAddress(String walletAddress);
    PortfolioProjection findFirstByWalletAddressOrderByIdDesc(String walletAddress);
    boolean existsByWalletAddress(String walletAddress);
    void deleteByWalletAddress(String walletAddress);
}