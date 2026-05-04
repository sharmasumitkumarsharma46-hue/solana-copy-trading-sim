package com.starter.solana.service.analyzer.swaps.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TokenPair {
    private String nativeToken;
    private String normalToken;
}