package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccountData {
    private String account;
    private Long nativeBalanceChange;
    private List<TokenBalanceChange> tokenBalanceChanges;
}