package com.starter.solana.service.scraperV2.gmgn.trendingCoins;

import com.starter.solana.service.scraperV2.BaseDataProcessor;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.CoinRank;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.TrendingCoinResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TrendingCoinProcessor extends BaseDataProcessor<TrendingCoinResponse, CoinRank, CoinRankFilterCriteria> {
    
    public TrendingCoinProcessor(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    @Override
    public Class<TrendingCoinResponse> getResponseType() {
        return TrendingCoinResponse.class;
    }

    @Override
    public List<CoinRank> extractData(TrendingCoinResponse response) {
        return response.getData().getRank();
    }

    @Override
    public List<CoinRank> filterData(List<CoinRank> data, CoinRankFilterCriteria criteria) {
        return CoinRankFilter.filterData(data, criteria);
    }
}