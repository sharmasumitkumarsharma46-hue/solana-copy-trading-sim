package com.starter.solana.service.helius;

import com.starter.solana.service.helius.annotation.HeliusRateLimit;
import com.starter.solana.service.helius.dto.HeliusSwapTransaction;
import com.starter.solana.service.helius.exception.HeliusApiException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.util.concurrent.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HeliusSwapService {
    private final String API_KEY = "4fc83a9b-cd5d-4668-b2e0-ade56ac2ba17";
    private final String BASE_URL = "https://api.helius.xyz/v0/addresses/{address}/transactions";
    private static final RateLimiter rateLimiter = RateLimiter.create(1);


    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);

    private final RestTemplate restTemplate;

    public List<HeliusSwapTransaction> getSwapsMinimum(String address, int minimumTransactions) {
        List<HeliusSwapTransaction> allSwaps = new ArrayList<>();
        String lastSignature = null;

        while (allSwaps.size() < minimumTransactions) {
            List<HeliusSwapTransaction> batch = getSwaps(address, lastSignature);

            if (batch.isEmpty()) {
                break;
            }

            allSwaps.addAll(batch);
            lastSignature = batch.getLast().getSignature();
        }

        return allSwaps;
    }

    public List<HeliusSwapTransaction> getSwapsWithRequestLimit(String address, int maxRequests) {
        List<HeliusSwapTransaction> allSwaps = new ArrayList<>();
        String lastSignature = null;
        int requestCount = 0;

        while (requestCount < maxRequests) {
            List<HeliusSwapTransaction> batch = getSwaps(address, lastSignature);
            requestCount++;

            if (batch.isEmpty()) {
                break;
            }

            allSwaps.addAll(batch);
            lastSignature = batch.getLast().getSignature();
        }

        return allSwaps;
    }

    public List<HeliusSwapTransaction> getSwapsFromTime(String address, long fromTimestamp) {
        List<HeliusSwapTransaction> allSwaps = new ArrayList<>();
        String lastSignature = null;

        while (true) {
            List<HeliusSwapTransaction> batch = getSwaps(address, lastSignature);

            if (batch.isEmpty()) {
                break;
            }

            List<HeliusSwapTransaction> validTransactions = batch.stream()
                    .filter(tx -> tx.getTimestamp() >= fromTimestamp)
                    .toList();

            allSwaps.addAll(validTransactions);

            long lastTransactionTimestamp = batch.getLast().getTimestamp();
            if (lastTransactionTimestamp < fromTimestamp) {
                break;
            }

            lastSignature = batch.getLast().getSignature();
        }

        return allSwaps;
    }

    public List<HeliusSwapTransaction> getSwaps(String address, String beforeSignature) {
        rateLimiter.acquire();

        String url = UriComponentsBuilder.fromUriString(BASE_URL)
                .queryParam("api-key", API_KEY)
                .queryParam("type", "SWAP")
                .queryParamIfPresent("before", Optional.ofNullable(beforeSignature))
                .build()
                .toUriString();

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                String.class,
                address
        );

        try {
            return mapper.readValue(
                    response.getBody(),
                    mapper.getTypeFactory().constructCollectionType(List.class, HeliusSwapTransaction.class)
            );
        } catch (Exception e) {
            throw new HeliusApiException("Failed to parse Helius API response", e);
        }
    }

}