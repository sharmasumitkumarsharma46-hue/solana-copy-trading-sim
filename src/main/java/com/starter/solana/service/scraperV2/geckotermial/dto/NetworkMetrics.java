package com.starter.solana.service.scraperV2.geckotermial.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class NetworkMetrics {
    @JsonProperty("total_swap_volume_usd_24h")
    private String totalSwapVolumeUsd24h;

    @JsonProperty("total_swap_volume_usd_48h_24h")
    private String totalSwapVolumeUsd48h24h;

    @JsonProperty("total_swap_count_24h")
    private Integer totalSwapCount24h;

    @JsonProperty("total_swap_count_48h_24h")
    private String totalSwapVolumePercentChange24h;
}