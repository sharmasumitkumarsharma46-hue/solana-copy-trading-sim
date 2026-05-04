package com.starter.solana.service.solscan.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenMetaResponse {
    private boolean success;
    private TokenMeta data;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TokenMeta {
        private String supply;
        private String address;
        private String name;
        private String symbol;
        private String icon;
        private Integer decimals;
        private Integer holder;
        private String creator;
        private String create_tx;
        private Long created_time;
        private String first_mint_tx;
        private Long first_mint_time;
        private Double price;
        private Long volume_24h;
        private Long market_cap;
        private Integer market_cap_rank;
        private Double price_change_24h;
    }
}
