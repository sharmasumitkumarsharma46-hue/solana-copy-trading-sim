package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto;

import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PumpCoinData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PumpCoinResponse {
    private int code;
    private String msg;
    private PumpCoinData data;
}