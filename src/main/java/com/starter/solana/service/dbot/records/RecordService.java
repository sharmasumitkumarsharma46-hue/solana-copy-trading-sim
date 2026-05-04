package com.starter.solana.service.dbot.records;

import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.dbot.records.dto.RecordResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecordService {

    private final RestTemplate restTemplate;
    private static final int PAGE_SIZE = 20;

    @Value("${dbotx.apiKey}")
    private String API_KEY;

    public RecordService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public RecordResponse getAllRecords(RecordRequestParams params) {
        List<DbotxTransaction> allRecords = new ArrayList<>();
        int currentPage = 0;
        RecordResponse lastResponse;

        do {
            UriComponentsBuilder builder = UriComponentsBuilder
                    .fromHttpUrl("https://api-bot-v1.dbotx.com/account/follow_trades")
                    .queryParam("page", currentPage)
                    .queryParam("size", PAGE_SIZE)
                    .queryParam("chain", params.getChain());

            if (params.getType() != null) {
                builder.queryParam("type", params.getType());
            }
            if (params.getMyWallet() != null) {
                builder.queryParam("myWallet", params.getMyWallet());
            }
            if (params.getTargetWallet() != null) {
                builder.queryParam("targetWallet", params.getTargetWallet());
            }
            if (params.getConfigId() != null) {
                builder.queryParam("configId", params.getConfigId());
            }

            String url = builder.build().toUriString();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("X-API-KEY", API_KEY);

            HttpEntity<?> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<RecordResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    RecordResponse.class
            );

            if (response.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Failed to fetch records. Status code: " + response.getStatusCode());
            }

            lastResponse = response.getBody();
            if (lastResponse != null && lastResponse.getRes() != null && !lastResponse.getRes().isEmpty()) {
                allRecords.addAll(lastResponse.getRes());
                currentPage++;
            }

        } while (lastResponse != null && lastResponse.getRes() != null && lastResponse.getRes().size() == PAGE_SIZE);

        RecordResponse finalResponse = new RecordResponse();
        finalResponse.setErr(false);
        finalResponse.setRes(allRecords);
        finalResponse.setDocs(lastResponse != null ? lastResponse.getDocs() : null);

        return finalResponse;
    }


    public RecordResponse getAllRecords() {
        return getAllRecords(new RecordRequestParams());
    }
}