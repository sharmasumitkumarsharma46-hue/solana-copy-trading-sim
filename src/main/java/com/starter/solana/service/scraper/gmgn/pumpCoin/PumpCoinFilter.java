package com.starter.solana.service.scraper.gmgn.pumpCoin;

import com.starter.solana.service.scraper.FilterCriteria;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Objects;

@Slf4j
public class PumpCoinFilter {
    public static List<PumpCoinData> filterData(List<PumpCoinData> pumpingCoinsData, FilterCriteria pumpCoinFilterCriteria) {
        log.info("Filtered down to {} pump coins from initial {} records", pumpingCoinsData.size(), pumpingCoinsData.size()); // temp

        return pumpingCoinsData.stream()
                .filter(Objects::nonNull)
                .toList();
    }
}
