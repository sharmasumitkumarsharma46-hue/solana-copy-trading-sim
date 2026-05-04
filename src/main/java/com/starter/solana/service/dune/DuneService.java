package com.starter.solana.service.dune;

import com.google.common.util.concurrent.RateLimiter;
import com.google.gson.JsonParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.google.gson.JsonObject;

import java.net.URI;

@Service
public class DuneService {
    private final RestTemplate restTemplate;
    private final RetryTemplate retryTemplate;
    private final RateLimiter rateLimiter;
    private final String apiKey;

    public DuneService(RestTemplate restTemplate,
                       @Value("${dune.apiKey}") String apiKey) {
        this.restTemplate = restTemplate;
        this.retryTemplate = RetryTemplate.builder()
                .maxAttempts(20)
                .exponentialBackoff(100, 2, 10000)
                .build();;
        this.rateLimiter = RateLimiter.create(5.0);;
        this.apiKey = apiKey;
    }

    public String executeQuery(String queryId, String parameters) {
        URI uri = UriComponentsBuilder
                .fromHttpUrl("https://api.dune.com/api/v1/query")
                .pathSegment(queryId, "execute")
                .build()
                .toUri();

        HttpHeaders headers = setupHeaders();

        JsonObject requestBody = new JsonObject();
        if (parameters != null && !parameters.isEmpty()) {
            JsonParser parser = new JsonParser();
            JsonObject parametersJson = parser.parse(parameters).getAsJsonObject();
            requestBody.add("query_parameters", parametersJson);
        }
        requestBody.addProperty("performance", QueryEngine.MEDIUM.getValue());

        HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);

        return executeRequest(uri, entity, String.class, HttpMethod.POST);
    }

    public String executionStatus(String executionId) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl("https://api.dune.com/api/v1/execution")
                .pathSegment(executionId, "status");

        HttpHeaders headers = setupHeaders();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, String.class, HttpMethod.GET);
    }

    public String executionResult(String executionId) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl("https://api.dune.com/api/v1/execution")
                .pathSegment(executionId, "results");

        HttpHeaders headers = setupHeaders();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, String.class, HttpMethod.GET);
    }


    private <T> T executeRequest(URI uri, HttpEntity<?> entity, Class<T> responseType, HttpMethod method) {
        return retryTemplate.execute(context -> {
            rateLimiter.acquire();

            ResponseEntity<T> response = restTemplate.exchange(uri, method, entity, responseType);

            return response.getBody();
        });
    }

    private HttpHeaders setupHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Dune-API-Key", apiKey);
        return headers;
    }
}