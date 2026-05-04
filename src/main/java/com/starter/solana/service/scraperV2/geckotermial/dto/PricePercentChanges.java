package com.starter.solana.service.scraperV2.geckotermial.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class PricePercentChanges {
    @JsonProperty("last_5m")
    private String last5m;
    @JsonProperty("last_15m")
    private String last15m;
    @JsonProperty("last_30m")
    private String last30m;
    @JsonProperty("last_1h")
    private String last1h;
    @JsonProperty("last_6h")
    private String last6h;
    @JsonProperty("last_24h")
    private String last24h;
}