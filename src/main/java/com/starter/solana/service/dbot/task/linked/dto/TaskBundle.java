package com.starter.solana.service.dbot.task.linked.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TaskBundle {
    private Boolean enabled;
    private String name;
    private String chain;
    private List<String> dexFilter;
    private List<String> targetIds;
    private List<String> tokenBlacklist;
    private String walletId;
    private String groupId;
    private BuySettings buySettings;
    private SellSettings sellSettings;
}
