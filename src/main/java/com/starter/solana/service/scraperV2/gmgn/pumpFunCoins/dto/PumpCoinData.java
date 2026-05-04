package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto;

import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PairData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PumpCoinData {
    private List<PairData> pairs;
}