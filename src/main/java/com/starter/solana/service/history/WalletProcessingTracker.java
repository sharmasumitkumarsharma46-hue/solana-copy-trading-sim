package com.starter.solana.service.history;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
public class WalletProcessingTracker {
    private final ProcessingHistoryRepository processingHistoryRepository;
    private final int daysThreshold;

    public WalletProcessingTracker(ProcessingHistoryRepository processingHistoryRepository,
                                   @Value("${database.days-threshold}") int daysThreshold) {
        this.processingHistoryRepository = processingHistoryRepository;
        this.daysThreshold = daysThreshold;
    }

    public boolean wasProcessedRecently(String walletAddress) {
        Optional<ProcessingHistory> history = processingHistoryRepository.findByWalletAddress(walletAddress);
        if (history.isEmpty())
            return false;

        LocalDateTime deadline = LocalDateTime.now().minusDays(daysThreshold);
        return !history.get().getLastProcessed().isBefore(deadline);
    }

    public void trackProcessing(String walletAddress) {
        ProcessingHistory history = processingHistoryRepository.findByWalletAddress(walletAddress).orElse(new ProcessingHistory());
        history.setWalletAddress(walletAddress);
        history.setLastProcessed(LocalDateTime.now());
        processingHistoryRepository.save(history);
    }
}