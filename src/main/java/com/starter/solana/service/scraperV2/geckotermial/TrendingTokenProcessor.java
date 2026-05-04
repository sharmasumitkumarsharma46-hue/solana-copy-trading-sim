package com.starter.solana.service.scraperV2.geckotermial;

import com.starter.solana.service.scraperV2.BaseDataProcessor;
import com.starter.solana.service.scraperV2.geckotermial.dto.GeckoTerminalResponse;
import com.starter.solana.service.scraperV2.geckotermial.dto.PoolData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TrendingTokenProcessor extends BaseDataProcessor<GeckoTerminalResponse, PoolData, PoolDataFilterCriteria> {

    public TrendingTokenProcessor(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    @Override
    public Class<GeckoTerminalResponse> getResponseType() {
        return GeckoTerminalResponse.class;
    }

    @Override
    public List<PoolData> extractData(GeckoTerminalResponse response) {
        return response.getData();
    }

    @Override
    public List<PoolData> filterData(List<PoolData> data, PoolDataFilterCriteria criteria) {
        return PoolDataFilter.filterData(data, criteria);
    }
}