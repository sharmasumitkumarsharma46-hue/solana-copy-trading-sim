package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins;

import com.starter.solana.service.scraperV2.BaseDataProcessor;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PairData;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PumpCoinResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PumpCoinProcessor extends BaseDataProcessor<PumpCoinResponse, PairData, PumpCoinDataFilterCriteria> {
    
    public PumpCoinProcessor(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    @Override
    public Class<PumpCoinResponse> getResponseType() {
        return PumpCoinResponse.class;
    }

    @Override
    public List<PairData> extractData(PumpCoinResponse response) {
        return response.getData().getPairs();
    }

    @Override
    public List<PairData> filterData(List<PairData> data, PumpCoinDataFilterCriteria criteria) {
        return PumpCoinDataFilter.filterData(data, criteria);
    }
}