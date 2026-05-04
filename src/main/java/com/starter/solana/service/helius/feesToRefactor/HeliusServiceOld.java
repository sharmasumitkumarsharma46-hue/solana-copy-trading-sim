package com.starter.solana.service.helius.feesToRefactor;

import com.starter.solana.service.helius.feesToRefactor.dto.Transaction;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class HeliusServiceOld {
    private final String API_KEY = "4fc83a9b-cd5d-4668-b2e0-ade56ac2ba17";
    private final String BASE_URL = "https://api.helius.xyz/v0/addresses/{address}/transactions";

    private final RestTemplate restTemplate;

    public HeliusServiceOld(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Transaction> getTransactions(String address) {
        String url = BASE_URL + "?api-key=" + API_KEY;
        ResponseEntity<List<Transaction>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Transaction>>() {},
                address
        );
        return response.getBody();
    }
}