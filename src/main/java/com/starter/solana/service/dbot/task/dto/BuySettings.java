package com.starter.solana.service.dbot.task.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BuySettings {
    private Double maxSellTax;
    private Double maxBuyTax;
    private Long maxTokenAgeMs;
    private double minLpUsd;
    private boolean enabled;
    private double maxBuyAmountUI;
    private double maxSlippage;
    private int minLiquidity;
    private int minHolders;
    private boolean buyExist;
    private boolean skipFreezableToken;
    private boolean skipMintableToken;
    private int minBurnedLp;
    private int retries;
    private int concurrentNodes;
    private String buyAmountType;
    private double buyRatio;
    private Double targetMinAmountUI;
    private Double targetMaxAmountUI;
    private double reservedAmountUI;
    private double maxBalanceUI;
    private double maxTokenMCUSD;
    private double minTokenMCUSD;
    private boolean buyOncePerWallet;
    private double priorityFee;
    private int gasFeeDelta;
    private int maxFeePerGas;
    private boolean jitoEnabled;
    private boolean skipDelegatedToken;
    private boolean skipHoneyPot;
    private boolean skipNotOpensource;
}