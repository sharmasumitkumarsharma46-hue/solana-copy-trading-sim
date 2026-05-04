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
public class TransactionDetailsResponse {
    private boolean success;
    private TransactionData data;
    private MetadataData metadata;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TransactionData {
        @JsonProperty("block_id")
        private Long blockId;
        private Long fee;

        @JsonProperty("sol_bal_change")
        private List<SolBalanceChange> solBalChange;

        @JsonProperty("token_bal_change")
        private List<TokenBalanceChange> tokenBalChange;

        @JsonProperty("tokens_involved")
        private List<String> tokensInvolved;

        @JsonProperty("programs_involved")
        private List<String> programsInvolved;

        private List<String> signer;
        private Integer status;

        @JsonProperty("tx_hash")
        private String txHash;

        @JsonProperty("block_time")
        private Long blockTime;

        @JsonProperty("recent_block_hash")
        private String recentBlockHash;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SolBalanceChange {
        private String address;

        @JsonProperty("pre_balance")
        private String preBalance;

        @JsonProperty("post_balance")
        private String postBalance;

        @JsonProperty("change_amount")
        private String changeAmount;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TokenBalanceChange {
        private String address;

        @JsonProperty("change_type")
        private String changeType;

        @JsonProperty("change_amount")
        private String changeAmount;

        private Integer decimals;

        @JsonProperty("post_balance")
        private String postBalance;

        @JsonProperty("pre_balance")
        private String preBalance;

        @JsonProperty("token_address")
        private String tokenAddress;

        private String owner;

        @JsonProperty("post_owner")
        private String postOwner;

        @JsonProperty("pre_owner")
        private String preOwner;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MetadataData {
        private Map<String, TokenInfo> tokens;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TokenInfo {
        @JsonProperty("token_address")
        private String tokenAddress;

        @JsonProperty("token_name")
        private String tokenName;

        @JsonProperty("token_symbol")
        private String tokenSymbol;

        @JsonProperty("token_icon")
        private String tokenIcon;
    }
}