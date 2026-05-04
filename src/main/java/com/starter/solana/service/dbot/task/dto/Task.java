package com.starter.solana.service.dbot.task.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    private String id;
    private String accountId;
    private boolean enabled;
    private String name;
    private String chain;
    private String dexFilter;
    private List<String> targetIds;
    private String walletId;
    private BuySettings buySettings;
    private SellSettings sellSettings;
    private long updateAt;
    private long createAt;
    private String closeReason;
    private String walletName;
    private String walletAddress;
    private String walletType;
    private int pnlOrderCount;
    private String _id;
}