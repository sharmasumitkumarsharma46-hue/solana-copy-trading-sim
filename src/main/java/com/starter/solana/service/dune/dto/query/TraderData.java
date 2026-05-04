package com.starter.solana.service.dune.dto.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TraderData {
    @JsonProperty("trader_id")
    private String traderId;

    @JsonProperty("token_address")
    private String tokenAddress;

    @JsonProperty("realized_pnl")
    private Double realizedPnl;

    @JsonProperty("total_trades")
    private Long totalTrades;

    @JsonProperty("total_bought_usd")
    private Double totalBoughtUsd;

    @JsonProperty("total_sold_usd")
    private Double totalSoldUsd;

    @JsonProperty("roi_percent")
    private Double roiPercent;
}