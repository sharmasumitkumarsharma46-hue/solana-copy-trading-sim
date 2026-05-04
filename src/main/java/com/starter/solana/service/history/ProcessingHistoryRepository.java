package com.starter.solana.service.history;

import com.mongodb.client.result.DeleteResult;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Repository
public interface ProcessingHistoryRepository extends MongoRepository<ProcessingHistory, String> {
    Optional<ProcessingHistory> findByWalletAddress(String walletAddress);
    List<ProcessingHistory> findByLastProcessedBefore(LocalDateTime date);
}
