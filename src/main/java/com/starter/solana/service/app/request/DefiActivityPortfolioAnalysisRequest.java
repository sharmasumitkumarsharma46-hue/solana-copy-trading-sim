package com.starter.solana.service.app.request;

import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DefiActivityPortfolioAnalysisRequest implements AnalysisRequest {

    private List<PortfolioFilterParams> portfolioFilterParamsList;

    @Override
    public List<FilterCriteria> getFilters() {
        return new ArrayList<>(portfolioFilterParamsList);
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.DEFI_ACTIVITY_PORTFOLIO;
    }
}
