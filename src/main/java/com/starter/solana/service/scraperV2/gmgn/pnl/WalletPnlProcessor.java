package com.starter.solana.service.scraperV2.gmgn.pnl;

import com.starter.solana.service.scraperV2.BaseDataProcessor;
import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlData;
import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class WalletPnlProcessor extends BaseDataProcessor<WalletPnlResponse, WalletPnlData, WalletPnlDataFilterCriteria> {

    public WalletPnlProcessor(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    @Override
    public Class<WalletPnlResponse> getResponseType() {
        return WalletPnlResponse.class;
    }

    @Override
    public List<WalletPnlData> extractData(WalletPnlResponse response) {
        return Collections.singletonList(response.getData());
    }

    @Override
    public List<WalletPnlData> filterData(List<WalletPnlData> data, WalletPnlDataFilterCriteria criteria) {
        return WalletPnlDataFilter.filterData(data, criteria);
    }
}