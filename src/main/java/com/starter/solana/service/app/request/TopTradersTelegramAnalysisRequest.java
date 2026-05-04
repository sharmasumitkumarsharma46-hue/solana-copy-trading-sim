package com.starter.solana.service.app.request;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.topTraders.TopTraderDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class TopTradersTelegramAnalysisRequest implements AnalysisRequest {
    private TopTraderDataFilterCriteria topTraderDataFilterCriteria;
    private List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList;

    @Override
    public List<FilterCriteria> getFilters() {
        List<FilterCriteria> filters = new ArrayList<>();
        if (topTraderDataFilterCriteria != null) {
            filters.add(topTraderDataFilterCriteria);
        }
        if (smartMoneyAnalysisFilterCriteriaList != null) {
            filters.addAll(smartMoneyAnalysisFilterCriteriaList);
        }
        return filters;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.TOP_TRADERS_TELEGRAM;
    }
}