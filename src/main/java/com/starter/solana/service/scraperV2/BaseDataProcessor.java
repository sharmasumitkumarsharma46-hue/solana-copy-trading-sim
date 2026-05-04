package com.starter.solana.service.scraperV2;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public abstract class BaseDataProcessor<T, R, F> {
    protected final ObjectMapper objectMapper;

    protected BaseDataProcessor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public T parseResponse(String sourceCode) {
        try {
            return objectMapper.readValue(sourceCode, getResponseType());
        } catch (JsonProcessingException e) {
            throw new ScrapingException("Failed to parse response", e);
        }
    }

    public abstract Class<T> getResponseType();
    public abstract List<R> extractData(T response);
    public abstract List<R> filterData(List<R> data, F filterCriteria);
}
