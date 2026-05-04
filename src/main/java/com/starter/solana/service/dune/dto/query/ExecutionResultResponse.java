package com.starter.solana.service.dune.dto.query;

import com.starter.solana.service.dune.dto.QueryState;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.Instant;

@Data
public class ExecutionResultResponse {
    @JsonProperty("execution_id")
    private String executionId;

    @JsonProperty("query_id")
    private Long queryId;

    @JsonProperty("is_execution_finished")
    private boolean executionFinished;

    private QueryState state;

    @JsonProperty("submitted_at")
    private Instant submittedAt;

    @JsonProperty("expires_at")
    private Instant expiresAt;

    @JsonProperty("execution_started_at")
    private Instant executionStartedAt;

    @JsonProperty("execution_ended_at")
    private Instant executionEndedAt;

    private Result result;
}