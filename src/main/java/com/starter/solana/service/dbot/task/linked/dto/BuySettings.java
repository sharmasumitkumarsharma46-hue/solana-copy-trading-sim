package com.starter.solana.service.dbot.task.linked.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BuySettings {
    private boolean enabled;
    private Integer startHour;
    private Integer endHour;
    private String buyAmountType;
    private String maxBuyAmountUI;
    private Double buyRatio;
    private Double maxBalanceUI;
    private Double reservedAmountUI;
    private Double targetMinAmountUI;
    private Double targetMaxAmountUI;
    private Integer minTokenMCUSD;
    private Integer maxTokenMCUSD;
    private Double maxBuyTax;
    private Double maxSellTax;
    private String priorityFee;
    private Integer gasFeeDelta;
    private Integer maxFeePerGas;
    private boolean jitoEnabled;
    private Double jitoTip;
    private Double maxSlippage;
    private boolean skipFreezableToken;
    private boolean skipMintableToken;
    private boolean skipDelegatedToken;
    private boolean skipNotOpensource;
    private boolean skipHoneyPot;
    private boolean skipTargetIncreasePosition;
    private Double minBurnedLp;
    private Integer minLpUsd;
    private Long minTokenAgeMs;
    private Long maxTokenAgeMs;
    private Double maxTopHoldPercent;
    private Integer maxBuyTimesPerToken;
    private Double maxBuyAmountPerToken;
    private boolean buyExist;
    private boolean buyOncePerWallet;
    private Integer concurrentNodes;
    private Integer retries;
}