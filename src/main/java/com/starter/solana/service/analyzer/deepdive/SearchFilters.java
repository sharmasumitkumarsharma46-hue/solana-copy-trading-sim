package com.starter.solana.service.analyzer.deepdive;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SearchFilters {
    @JsonProperty("min_mcap")
    private int minMcap;

    @JsonProperty("max_mcap")
    private int maxMcap;
}
