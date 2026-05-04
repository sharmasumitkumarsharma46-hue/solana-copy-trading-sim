package com.starter.solana.service.app;

import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;
import com.starter.solana.service.app.strategy.AnalysisStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AnalysisService {
    private final Map<AnalysisType, AnalysisStrategy> strategies;
    private final MetricsCollector metricsCollector;

    public AnalysisService(List<AnalysisStrategy> strategyList, MetricsCollector metricsCollector) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(AnalysisStrategy::getType, Function.identity()));
        this.metricsCollector = metricsCollector;
    }

    public void analyze(AnalysisRequest request) {
        AnalysisStrategy strategy = strategies.get(request.getType());
        if (strategy == null)
            throw new UnsupportedOperationException("Unsupported analysis type: " + request.getType());

        long startTime = System.currentTimeMillis();
        boolean success = false;

        try {
            log.info("Starting analysis of type: {} with filters: {}", request.getType(), request.getFilters());
            strategy.execute(request);
            success = true;
        } catch (Exception e) {
            log.error("Error during analysis execution", e);
            throw e;
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            metricsCollector.recordAnalysisExecution(request.getType(), executionTime, success);
        }
    }

    public Map<AnalysisType, MetricsCollector.AnalysisMetrics> getMetrics() {
        return metricsCollector.getMetrics();
    }
}