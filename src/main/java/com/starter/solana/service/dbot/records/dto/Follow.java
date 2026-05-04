package com.starter.solana.service.dbot.records.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Follow {
    private String wallet;
    private TokenInfo send;
    private TokenInfo receive;
}