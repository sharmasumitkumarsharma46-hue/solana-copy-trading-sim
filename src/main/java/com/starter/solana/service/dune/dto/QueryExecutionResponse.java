package com.starter.solana.service.dune.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class QueryExecutionResponse {
    @JsonProperty("execution_id")
    private String executionId;

    private QueryState state;
}
