package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TokenBalanceChange {
    private String userAccount;
    private String tokenAccount;
    private RawTokenAmount rawTokenAmount;
    private String mint;
}