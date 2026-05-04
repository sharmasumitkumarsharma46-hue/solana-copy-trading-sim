package com.starter.solana.service.dbot.task.linked.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SellSettings {
    private boolean enabled;
    private Integer startHour;
    private Integer endHour;
    private String mode;
    private String sellAmountType;
    private Double xTargetRatio;
    private String sellSpeedType;
    private Double targetMinAmountUI;
    private Double targetMaxAmountUI;
    private Double stopEarnPercent;
    private Double stopLossPercent;
    private List<StopGroup> stopEarnGroup;
    private List<StopGroup> stopLossGroup;
    private Long pnlOrderExpireDelta;
    private boolean pnlOrderExpireExecute;
    private String sellMode;
    private Double migrateSellPercent;
    private Double minDevSellPercent;
    private Double devSellPercent;
    private String priorityFee;
    private Integer gasFeeDelta;
    private Integer maxFeePerGas;
    private boolean jitoEnabled;
    private Double jitoTip;
    private Double maxSlippage;
    private Integer concurrentNodes;
    private Integer retries;
}