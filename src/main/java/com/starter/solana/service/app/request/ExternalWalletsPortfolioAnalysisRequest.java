package com.starter.solana.service.app.request;

import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.topTraders.TopTraderDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class ExternalWalletsPortfolioAnalysisRequest implements AnalysisRequest {
    private List<String> wallets;
    private List<PortfolioFilterParams> portfolioFilterParamsList;

    @Override
    public List<FilterCriteria> getFilters() {
        return new ArrayList<>(portfolioFilterParamsList);
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.EXTERNAL_WALLETS_PORTFOLIO;
    }
}