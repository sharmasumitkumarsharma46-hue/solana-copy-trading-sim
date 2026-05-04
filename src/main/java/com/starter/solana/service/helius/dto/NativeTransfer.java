package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NativeTransfer {
    private String fromUserAccount;
    private String toUserAccount;
    private Long amount;
}