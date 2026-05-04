package com.starter.solana.service.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnalysisConfig {
    
    @Bean
    public MetricsCollector metricsCollector() {
        return new MetricsCollector();
    }
}