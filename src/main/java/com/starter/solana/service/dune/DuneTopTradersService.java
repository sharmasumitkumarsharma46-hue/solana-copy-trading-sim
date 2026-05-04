package com.starter.solana.service.dune;

import com.starter.solana.service.dune.dto.ExecutionStatusResponse;
import com.starter.solana.service.dune.dto.QueryExecutionResponse;
import com.starter.solana.service.dune.dto.QueryState;
import com.starter.solana.service.dune.dto.query.ExecutionResultResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DuneTopTradersService {
    private final DuneService duneService;
    private final ObjectMapper objectMapper;
    private final String topTradersQueryId;

    public DuneTopTradersService(DuneService duneService,
                                 ObjectMapper objectMapper,
                                 @Value("${dune.query.id.top-traders}") String topTradersQueryId) {
        this.duneService = duneService;
        this.objectMapper = objectMapper;
        this.topTradersQueryId = topTradersQueryId;
    }

    public ExecutionResultResponse executeQueryAndWaitForResult(TopTradersQueryParameters parameters) {
        QueryExecutionResponse topTraders = findTopTraders(parameters);
        ExecutionStatusResponse status = getStatus(topTraders.getExecutionId());

        while (status.getState() != QueryState.QUERY_STATE_COMPLETED) {
            switch (status.getState()) {
                case QUERY_STATE_FAILED:
                    throw new RuntimeException("Query execution failed");
                case QUERY_STATE_CANCELLED:
                    throw new RuntimeException("Query execution was cancelled");
                case QUERY_STATE_EXPIRED:
                    throw new RuntimeException("Query execution expired");
                case QUERY_STATE_COMPLETED_PARTIAL:
                    throw new RuntimeException("Partially completed query, wait for completion");
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Thread interrupted while waiting for query execution", e);
            }
            status = getStatus(topTraders.getExecutionId());
        }

        return getResult(topTraders.getExecutionId());
    }


    public QueryExecutionResponse findTopTraders(TopTradersQueryParameters parameters) {
        String paramJson;
        try {
            paramJson = objectMapper.writeValueAsString(parameters);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize parameters", e);
        }

        String jsonResponse = duneService.executeQuery(topTradersQueryId, paramJson);

        try {
            return objectMapper.readValue(jsonResponse, QueryExecutionResponse.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize response", e);
        }
    }

    public ExecutionStatusResponse getStatus(String executionId) {
        String jsonResponse = duneService.executionStatus(executionId);
        try {
            return objectMapper.readValue(jsonResponse, ExecutionStatusResponse.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public ExecutionResultResponse getResult(String executionId) {
        String jsonResponse = duneService.executionResult(executionId);
        try {
            return objectMapper.readValue(jsonResponse, ExecutionResultResponse.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


    }
}
