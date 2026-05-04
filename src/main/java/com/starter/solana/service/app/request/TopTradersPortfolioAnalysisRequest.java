package com.starter.solana.service.app.request;

import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.scraperV2.gmgn.topTraders.TopTraderDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class TopTradersPortfolioAnalysisRequest implements AnalysisRequest {
    private TopTraderDataFilterCriteria topTraderDataFilterCriteria;
    private List<PortfolioFilterParams> portfolioFilterParamsList;

    @Override
    public List<FilterCriteria> getFilters() {
        List<FilterCriteria> filters = new ArrayList<>();
        if (topTraderDataFilterCriteria != null) {
            filters.add(topTraderDataFilterCriteria);
        }
        if (portfolioFilterParamsList != null) {
            filters.addAll(portfolioFilterParamsList);
        }
        return filters;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.TOP_TRADERS_PORTFOLIO;
    }
}