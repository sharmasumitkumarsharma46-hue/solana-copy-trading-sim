package com.starter.solana.service.scraperV2.gmgn.pnl;

import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlData;
import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlResponse;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsService;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsUrlBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class WalletPnlZenrowsBasicStrategy implements ScrapingStrategy<WalletPnlData, WalletPnlDataFilterCriteria> {
    private final WalletPnlProcessor processor;

    public WalletPnlZenrowsBasicStrategy(WalletPnlProcessor processor) {
        this.processor = processor;
    }

    @Override
    public List<WalletPnlData> scrape(String url, WalletPnlDataFilterCriteria criteria) {
        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(false)
                .withPremiumProxies(false);

        String sourceCode = ZenRowsService.takeSourceCode(builder);

        WalletPnlResponse response = processor.parseResponse(sourceCode);
        List<WalletPnlData> data = processor.extractData(response);
        return processor.filterData(data, criteria);
    }
}