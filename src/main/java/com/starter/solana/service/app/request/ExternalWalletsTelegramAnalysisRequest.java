package com.starter.solana.service.app.request;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class ExternalWalletsTelegramAnalysisRequest implements AnalysisRequest {
    private List<String> wallets;
    private List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList;

    @Override
    public List<FilterCriteria> getFilters() {
        return new ArrayList<>(smartMoneyAnalysisFilterCriteriaList);
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.EXTERNAL_WALLETS_TELEGRAM;
    }
}