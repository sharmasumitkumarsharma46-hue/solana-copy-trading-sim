package com.starter.solana.service.app.request;

import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.topTraders.TopTraderDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class TopTradersScraperAnalysisRequest implements AnalysisRequest {
    private TopTraderDataFilterCriteria topTraderDataFilterCriteria;
    private List<WalletPnlDataFilterCriteria> walletPnlDataFilterCriteriaList;

    @Override
    public List<FilterCriteria> getFilters() {
        List<FilterCriteria> filters = new ArrayList<>();
        if (topTraderDataFilterCriteria != null) {
            filters.add(topTraderDataFilterCriteria);
        }
        if (walletPnlDataFilterCriteriaList != null) {
            filters.addAll(walletPnlDataFilterCriteriaList);
        }
        return filters;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.TOP_TRADERS_SCRAPER;
    }
}