package com.starter.solana.service.solscan.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenMarketInfoResponse {
    private boolean success;
    private PoolData data;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PoolData {
        private String pool_address;
        private String program_id;
        private String token1;
        private String token2;
        private String token1_account;
        private String token2_account;
        private BigDecimal token1_amount;
        private BigDecimal token2_amount;
    }
}
