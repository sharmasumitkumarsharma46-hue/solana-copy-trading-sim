package com.starter.solana.service.scraperV2.gmgn.topTraders;

import com.starter.solana.service.scraperV2.BaseDataProcessor;
import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderData;
import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TopTraderProcessor extends BaseDataProcessor<TopTraderResponse, TopTraderData, TopTraderDataFilterCriteria> {
    
    public TopTraderProcessor(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    @Override
    public Class<TopTraderResponse> getResponseType() {
        return TopTraderResponse.class;
    }

    @Override
    public List<TopTraderData> extractData(TopTraderResponse response) {
        return response.getData();
    }

    @Override
    public List<TopTraderData> filterData(List<TopTraderData> data, TopTraderDataFilterCriteria criteria) {
        return TopTraderDataFilter.filterData(data, criteria);
    }
}