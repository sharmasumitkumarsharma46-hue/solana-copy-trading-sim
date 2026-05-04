package com.starter.solana.service.analyzer.sol;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TradingAnalysisRepository extends MongoRepository<TradingAnalysis, String> {
    TradingAnalysis findByWalletAddress(String walletAddress);
    TradingAnalysisProjection findFirstByWalletAddressOrderByIdDesc(String walletAddress);
    List<TradingAnalysisProjection> findAllProjectedBy();
}
