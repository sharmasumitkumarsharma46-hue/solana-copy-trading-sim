package com.starter.solana.service.scraperV2.geckotermial.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class TokenValueData {
    @JsonProperty("fdv_in_usd")
    private Double fdvInUsd;
    @JsonProperty("market_cap_in_usd")
    private Double marketCapInUsd;
    @JsonProperty("market_cap_to_holders_ratio")
    private Double marketCapToHoldersRatio;
}