package com.starter.solana.service.dune.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class ExecutionStatusResponse {
    @JsonProperty("execution_id")
    private String executionId;

    @JsonProperty("query_id")
    private Long queryId;

    @JsonProperty("is_execution_finished")
    private boolean isExecutionFinished;

    private QueryState state;

    @JsonProperty("submitted_at")
    private String submittedAt;

    @JsonProperty("expires_at")
    private String expiresAt;

    public OffsetDateTime getSubmittedAtParsed() {
        return submittedAt != null ? OffsetDateTime.parse(submittedAt) : null;
    }

    public OffsetDateTime getExpiresAtParsed() {
        return expiresAt != null ? OffsetDateTime.parse(expiresAt) : null;
    }
}
