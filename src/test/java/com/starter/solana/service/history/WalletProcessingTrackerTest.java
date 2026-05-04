package com.starter.solana.service.history;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.time.Instant;

@SpringBootTest
class WalletProcessingTrackerTest {

    @Autowired
    WalletProcessingTracker walletProcessingTracker;

    @Test
    void measureWasProcessedRecentlyPerformance() {
        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";

        int iterations = 1000;

        Instant start = Instant.now();

        for (int i = 0; i < iterations; i++) {
            walletProcessingTracker.wasProcessedRecently(walletAddress);
        }

        Duration duration = Duration.between(start, Instant.now());
        double averageTimeMs = (duration.toNanos() / 1_000_000.0) / iterations;

        System.out.printf("Average execution time: %.3f ms%n", averageTimeMs);
        System.out.printf("Total time for %d iterations: %d ms%n", iterations, duration.toMillis());
    }
}