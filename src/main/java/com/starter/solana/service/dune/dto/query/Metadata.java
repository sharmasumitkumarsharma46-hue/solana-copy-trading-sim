package com.starter.solana.service.dune.dto.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class Metadata {
    @JsonProperty("column_names")
    private List<String> columnNames;

    @JsonProperty("column_types")
    private List<String> columnTypes;

    @JsonProperty("row_count")
    private Long rowCount;

    @JsonProperty("result_set_bytes")
    private Long resultSetBytes;

    @JsonProperty("total_row_count")
    private Long totalRowCount;

    @JsonProperty("total_result_set_bytes")
    private Long totalResultSetBytes;

    @JsonProperty("datapoint_count")
    private Long datapointCount;

    @JsonProperty("pending_time_millis")
    private Long pendingTimeMillis;

    @JsonProperty("execution_time_millis")
    private Long executionTimeMillis;
}