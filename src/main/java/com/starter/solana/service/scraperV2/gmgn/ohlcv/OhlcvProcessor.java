package com.starter.solana.service.scraperV2.gmgn.ohlcv;

import com.starter.solana.service.scraperV2.BaseDataProcessor;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OhlcvProcessor extends BaseDataProcessor<OhlcvResponse, OhlcvData, OhlcvDataFilterCriteria> {

    public OhlcvProcessor(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    @Override
    public Class<OhlcvResponse> getResponseType() {
        return OhlcvResponse.class;
    }

    @Override
    public List<OhlcvData> extractData(OhlcvResponse response) {
        return response.getData().getList();
    }

    @Override
    public List<OhlcvData> filterData(List<OhlcvData> data, OhlcvDataFilterCriteria criteria) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}