package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TokenTransfer {
    private String fromTokenAccount;
    private String toTokenAccount;
    private String fromUserAccount;
    private String toUserAccount;
    private BigDecimal tokenAmount;
    private String mint;
    private String tokenStandard;
}