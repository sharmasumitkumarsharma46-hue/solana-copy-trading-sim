package com.starter.solana.service.scraperV2.geckotermial.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class Relationships {
    private DexRelation dex;
    private TokensRelation tokens;
    @JsonProperty("pool-metric")
    private PoolMetricRelation poolMetric;
}
