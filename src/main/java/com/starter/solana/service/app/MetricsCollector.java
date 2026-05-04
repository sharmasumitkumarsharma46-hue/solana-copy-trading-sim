package com.starter.solana.service.app;

import com.starter.solana.service.app.request.AnalysisType;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class MetricsCollector {
    private final Map<AnalysisType, AnalysisMetrics> metricsMap = new ConcurrentHashMap<>();

    @Data
    public static class AnalysisMetrics {
        private long totalExecutions;
        private long totalExecutionTime;
        private long successfulExecutions;
        private long failedExecutions;
        private long lastExecutionTime;
        
        public synchronized void recordExecution(long executionTime, boolean success) {
            totalExecutions++;
            totalExecutionTime += executionTime;
            if (success) {
                successfulExecutions++;
            } else {
                failedExecutions++;
            }
            lastExecutionTime = System.currentTimeMillis();
        }
    }

    public void recordAnalysisExecution(AnalysisType type, long executionTime, boolean success) {
        metricsMap.computeIfAbsent(type, k -> new AnalysisMetrics())
                 .recordExecution(executionTime, success);
    }

    public Map<AnalysisType, AnalysisMetrics> getMetrics() {
        return new HashMap<>(metricsMap);
    }
}