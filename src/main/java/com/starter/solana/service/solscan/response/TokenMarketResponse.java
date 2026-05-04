package com.starter.solana.service.solscan.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TokenMarketResponse {
    private boolean success;
    private List<MarketData> data;
    private Map<String, Object> metadata;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MarketData {
        @JsonProperty("pool_id")
        private String poolId;

        @JsonProperty("program_id")
        private String programId;

        @JsonProperty("token_1")
        private String token1;

        @JsonProperty("token_2")
        private String token2;

        @JsonProperty("token_account_1")
        private String tokenAccount1;

        @JsonProperty("token_account_2")
        private String tokenAccount2;

        @JsonProperty("total_trades_24h")
        private Integer totalTrades24h;

        @JsonProperty("total_volume_24h")
        private Integer totalVolume24h;
    }
}