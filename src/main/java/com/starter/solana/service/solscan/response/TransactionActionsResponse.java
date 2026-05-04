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
public class TransactionActionsResponse {
    private boolean success;
    private TransactionData data;
    private MetadataData metadata;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TransactionData {
        @JsonProperty("tx_hash")
        private String txHash;

        @JsonProperty("block_id")
        private Long blockId;

        @JsonProperty("block_time")
        private Long blockTime;

        private String time;
        private Long fee;
        private List<Transfer> transfers;
        private List<Activity> activities;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Transfer {
        @JsonProperty("source_owner")
        private String sourceOwner;

        private String source;
        private String destination;

        @JsonProperty("destination_owner")
        private String destinationOwner;

        @JsonProperty("transfer_type")
        private String transferType;

        @JsonProperty("token_address")
        private String tokenAddress;

        private Integer decimals;

        @JsonProperty("amount_str")
        private String amountStr;

        private Long amount;

        @JsonProperty("program_id")
        private String programId;

        @JsonProperty("outer_program_id")
        private String outerProgramId;

        @JsonProperty("ins_index")
        private Integer insIndex;

        @JsonProperty("outer_ins_index")
        private Integer outerInsIndex;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Activity {
        private String name;

        @JsonProperty("activity_type")
        private String activityType;

        @JsonProperty("program_id")
        private String programId;

        private ActivityData data;

        @JsonProperty("ins_index")
        private Integer insIndex;

        @JsonProperty("outer_ins_index")
        private Integer outerInsIndex;

        @JsonProperty("outer_program_id")
        private String outerProgramId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ActivityData {
        @JsonProperty("amm_id")
        private String ammId;

        @JsonProperty("amm_authoriy")
        private String ammAuthority;

        private String account;

        @JsonProperty("token_1")
        private String token1;

        @JsonProperty("token_2")
        private String token2;

        @JsonProperty("amount_1")
        private Long amount1;

        @JsonProperty("amount_1_str")
        private String amount1Str;

        @JsonProperty("amount_2")
        private Long amount2;

        @JsonProperty("amount_2_str")
        private String amount2Str;

        @JsonProperty("token_decimal_1")
        private Integer tokenDecimal1;

        @JsonProperty("token_decimal_2")
        private Integer tokenDecimal2;

        @JsonProperty("token_account_1_1")
        private String tokenAccount11;

        @JsonProperty("token_account_1_2")
        private String tokenAccount12;

        @JsonProperty("token_account_2_1")
        private String tokenAccount21;

        @JsonProperty("token_account_2_2")
        private String tokenAccount22;

        @JsonProperty("owner_1")
        private String owner1;

        @JsonProperty("owner_2")
        private String owner2;

        @JsonProperty("fee_account_1")
        private String feeAccount1;

        @JsonProperty("fee_account_2")
        private String feeAccount2;

        @JsonProperty("fee_ammount")
        private Long feeAmount;

        @JsonProperty("fee_token")
        private String feeToken;

        @JsonProperty("fee_token_decimal")
        private Integer feeTokenDecimal;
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