package com.starter.solana.service.dbot.task.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SellSettings {
    private boolean enabled;
    private String sellAmountType;
    private String sellSpeedType;
    private double maxSlippage;
    private int retries;
    private int concurrentNodes;
    private String mode;
    private Double stopEarnPercent;
    private Double stopLossPercent;
    private double priorityFee;
    private int gasFeeDelta;
    private int maxFeePerGas;
    private boolean jitoEnabled;
    private String stopEarnGroup;
    private String stopLossGroup;
}