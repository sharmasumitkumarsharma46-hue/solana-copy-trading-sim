package com.starter.solana.service.scraperV2.geckotermial.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoolAttributes {
    private String address;

    private String name;

    @JsonProperty("from_volume_in_usd")
    private String fromVolumeInUsd;

    @JsonProperty("to_volume_in_usd")
    private String toVolumeInUsd;

    @JsonProperty("api_address")
    private String apiAddress;

    @JsonProperty("swap_count_24h")
    private Integer swapCount24h;

    @JsonProperty("price_percent_change")
    private String pricePercentChange;

    @JsonProperty("price_percent_changes")
    private PricePercentChanges pricePercentChanges;

    @JsonProperty("pool_fee")
    private String poolFee;

    @JsonProperty("base_token_id")
    private String baseTokenId;

    @JsonProperty("token_value_data")
    private Map<String, TokenValueData> tokenValueData;

    @JsonProperty("price_in_usd")
    private String priceInUsd;

    @JsonProperty("reserve_in_usd")
    private String reserveInUsd;

    @JsonProperty("pool_created_at")
    private String poolCreatedAt;

    @JsonProperty("aggregate_network_metrics")
    private NetworkMetrics aggregatedNetworkMetrics;
}