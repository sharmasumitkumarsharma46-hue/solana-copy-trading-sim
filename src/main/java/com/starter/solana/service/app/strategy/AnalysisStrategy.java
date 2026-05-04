package com.starter.solana.service.app.strategy;

import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;

public interface AnalysisStrategy {
    AnalysisType getType();
    void execute(AnalysisRequest request);
}