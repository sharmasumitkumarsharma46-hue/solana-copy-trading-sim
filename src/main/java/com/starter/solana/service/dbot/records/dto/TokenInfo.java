package com.starter.solana.service.dbot.records.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenInfo {
    private String amount;
    private TokenDetails info;
}