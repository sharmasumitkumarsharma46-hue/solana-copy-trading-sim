package com.starter.solana.service.rabbitmq.message;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class GmgnTelegramTaskMessage {
    private String id;
    private String walletAddress;
    private List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList;
}
