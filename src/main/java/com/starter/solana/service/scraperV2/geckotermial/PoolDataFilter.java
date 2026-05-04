package com.starter.solana.service.scraperV2.geckotermial;

import com.starter.solana.service.scraperV2.geckotermial.dto.PoolData;
import com.starter.solana.service.scraperV2.geckotermial.dto.TokenValueData;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
public class PoolDataFilter {
    public static List<PoolData> filterData(List<PoolData> dataList, PoolDataFilterCriteria criteria) {
        return dataList;
    }
}