package com.starter.solana.service.analyzer.sol;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@SpringBootTest
class TradingAnalysisRepositoryPerformanceTest {

    @Autowired
    private TradingAnalysisRepository repository;

    @Test
    void testFindAllProjectedByPerformance() {
        long startTime = System.currentTimeMillis();

        List<TradingAnalysisProjection> analyses = repository.findAllProjectedBy();

        long duration = System.currentTimeMillis() - startTime;

        System.out.println("Liczba znalezionych analiz: " + analyses.size());
        System.out.println("Czas zapytania: " + duration + "ms");
        System.out.println("Czas zapytania: " + duration/1000.0 + "s");
    }

    @Test
    void testMultipleFindAllProjectedByPerformance() {
        int numberOfTests = 5;
        List<Long> durations = new ArrayList<>();

        for (int i = 0; i < numberOfTests; i++) {
            long startTime = System.currentTimeMillis();
            List<TradingAnalysisProjection> analyses = repository.findAllProjectedBy();
            long duration = System.currentTimeMillis() - startTime;
            durations.add(duration);

            System.out.println("Test " + (i + 1) + "/" + numberOfTests + ": "
                    + duration + "ms, znaleziono " + analyses.size() + " analiz");

            try {
                Thread.sleep(1000); // przerwa midzy testami
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        DoubleSummaryStatistics stats = durations.stream()
                .mapToDouble(Long::doubleValue)
                .summaryStatistics();

        System.out.println("\nStatystyki wykonania zapytania:");
        System.out.println("redni czas: " + stats.getAverage() + "ms");
        System.out.println("Min czas: " + stats.getMin() + "ms");
        System.out.println("Max czas: " + stats.getMax() + "ms");
        System.out.println("Odchylenie standardowe: " + calculateStandardDeviation(durations, stats.getAverage()) + "ms");
    }

    private double calculateStandardDeviation(List<Long> durations, double mean) {
        return Math.sqrt(durations.stream()
                .mapToDouble(duration -> Math.pow(duration - mean, 2))
                .average()
                .orElse(0.0));
    }
}