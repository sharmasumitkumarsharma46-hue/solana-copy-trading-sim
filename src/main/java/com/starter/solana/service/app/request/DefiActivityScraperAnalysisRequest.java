package com.starter.solana.service.app.request;

import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DefiActivityScraperAnalysisRequest implements AnalysisRequest {
    private List<WalletPnlDataFilterCriteria> walletPnlDataFilterCriteriaList;

    @Override
    public List<FilterCriteria> getFilters() {
        return new ArrayList<>(walletPnlDataFilterCriteriaList);
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.DEFI_ACTIVITY_SCRAPER;
    }
}
