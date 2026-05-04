package com.starter.solana.service.dbot.records.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DbotxTransaction {
    private String id;
    private long timestamp;
    private long createAt;
    private String state;
    private String chain;
    private String configId;
    private String configName;
    private String wallet;
    private String type;
    private String pair;
    private double dbotFeeRate;
    private String dbotFee;
    private String errorCode;
    private String errorMessage;
    private String skipReason;
    private Follow follow;
    private TokenInfo send;
    private TokenInfo receive;
    private Tax tax;
    private Links links;
}