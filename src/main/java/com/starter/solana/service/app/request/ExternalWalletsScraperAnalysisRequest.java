package com.starter.solana.service.app.request;

import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class ExternalWalletsScraperAnalysisRequest implements AnalysisRequest {
    private List<String> wallets;
    private List<WalletPnlDataFilterCriteria> walletPnlDataFilterCriteriaList;

    @Override
    public List<FilterCriteria> getFilters() {
        return new ArrayList<>(walletPnlDataFilterCriteriaList);
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.EXTERNAL_WALLETS_SCRAPER;
    }
}