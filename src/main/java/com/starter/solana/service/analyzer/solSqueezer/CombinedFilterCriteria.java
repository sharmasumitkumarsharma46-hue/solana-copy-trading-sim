package com.starter.solana.service.analyzer.solSqueezer;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import lombok.Data;

import java.util.List;

@Data
public class CombinedFilterCriteria {
    private List<SolSqueezerAnalysisFilterCriteria> solSqueezerCriteria;
    private List<SmartMoneyAnalysisFilterCriteria> gmgnCriteria;
}
