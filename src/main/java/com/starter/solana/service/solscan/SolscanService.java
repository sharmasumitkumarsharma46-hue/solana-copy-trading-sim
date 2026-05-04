package com.starter.solana.service.solscan;

import com.starter.solana.service.solscan.params.*;
import com.starter.solana.service.solscan.response.*;
import com.google.common.util.concurrent.RateLimiter;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@Service
@Getter
public class SolscanService {

    private final RestTemplate restTemplate;
    private final RetryTemplate retryTemplate;
    private final RateLimiter rateLimiter;

    @Value("${solscan.apiKey}")
    private String API_KEY;

    @Value("${solscan.token.sol}")
    private String sol;

    @Value("${solscan.token.wsol}")
    private String wsol;

    public SolscanService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        this.retryTemplate = RetryTemplate.builder()
                .maxAttempts(20)
                .exponentialBackoff(100, 2, 10000) // initial=100ms, multiplier=2, max=10000ms
                .retryOn(HttpClientErrorException.TooManyRequests.class)
                .build();
        this.rateLimiter = RateLimiter.create(15.0);
    }

    public TokenDefiActivityResponse getTokenDefiActivities(TokenDefiActivitiesParams params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/token/defi/activities")
                .queryParam("address", params.getAddress());

        Optional.ofNullable(params.getActivity_type())
                .filter(activityTypes -> !activityTypes.isEmpty())
                .ifPresent(activityTypes -> activityTypes.forEach(type ->
                        builder.queryParam("activity_type[]", type)));

        Optional.ofNullable(params.getFrom())
                .ifPresent(v -> builder.queryParam("from", v));

        Optional.ofNullable(params.getPlatform())
                .filter(platforms -> !platforms.isEmpty())
                .ifPresent(platforms -> platforms.forEach(platform ->
                        builder.queryParam("platform[]", platform)));

        Optional.ofNullable(params.getSource())
                .filter(sources -> !sources.isEmpty())
                .ifPresent(sources -> sources.forEach(source ->
                        builder.queryParam("source[]", source)));

        Optional.ofNullable(params.getToken())
                .ifPresent(v -> builder.queryParam("token", v));

        Optional.ofNullable(params.getBlock_time())
                .ifPresent(v -> builder.queryParam("block_time", v));

        Optional.ofNullable(params.getPage())
                .ifPresent(v -> builder.queryParam("page", v));

        Optional.ofNullable(params.getPage_size())
                .ifPresent(v -> builder.queryParam("page_size", v.getValue()));

        Optional.ofNullable(params.getSort_by())
                .ifPresent(v -> builder.queryParam("sort_by", v.getValue()));

        Optional.ofNullable(params.getSort_order())
                .ifPresent(v -> builder.queryParam("sort_order", v.getValue()));

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TokenDefiActivityResponse.class);
    }

    public WalletTokenAccountsResponse getWalletTokenAccounts(WalletTokenAccountsParams params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/account/token-accounts")
                .queryParam("address", params.getAddress());

        Optional.ofNullable(params.getType())
                .ifPresent(type -> builder.queryParam("type", type.name().toLowerCase()));

        Optional.of(params.getPage())
                .ifPresent(page -> builder.queryParam("page", page));

        Optional.of(params.getPageSize())
                .ifPresent(size -> builder.queryParam("page_size", size.getValue()));

        Optional.of(params.isHideZero())
                .ifPresent(hide -> builder.queryParam("hide_zero", hide));

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);


        return executeRequest(builder.build().toUri(), entity, WalletTokenAccountsResponse.class);
    }

    public AccountDetailsResponse getAccDetails(String address) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/account/detail")
                .queryParam("address", address);

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, AccountDetailsResponse.class);
    }

    public BlockTransactionsResponse getBlockTransactions(BlockTransactionsParams params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/block/transactions")
                .queryParam("block", params.getBlock());

        Optional.ofNullable(params.getPage())
                .ifPresent(v -> builder.queryParam("page", v));

        Optional.ofNullable(params.getPage_size())
                .ifPresent(v -> builder.queryParam("page_size", v.getValue()));

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, BlockTransactionsResponse.class);
    }

    public TransactionDetailsResponse getTxDetails(String txHash) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/transaction/detail")
                .queryParam("tx", txHash);

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TransactionDetailsResponse.class);
    }

    public TransactionActionsResponse getTxActions(String txHash){
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/transaction/actions")
                .queryParam("tx", txHash);

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TransactionActionsResponse.class);
    }

    public TokenMetaResponse getTokenMeta(String tokenAddress) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/token/meta")
                .queryParam("address", tokenAddress);

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TokenMetaResponse.class);
    }

    public TokenHistoricalPriceResponse getTokenHistoricalPrice(TokenHistoricalPriceParams params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/token/price")
                .queryParam("address", params.getAddress());

        Optional.ofNullable(params.getTime())
                .filter(times -> !times.isEmpty())
                .ifPresent(times -> times.forEach(time ->
                        builder.queryParam("time[]", time)));

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TokenHistoricalPriceResponse.class);
    }

    public TokenMarketResponse getTokenMarkets(TokenMarketParams params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/token/markets");

        Optional.ofNullable(params.getToken())
                .filter(tokens -> !tokens.isEmpty())
                .ifPresent(tokens -> tokens.forEach(token ->
                        builder.queryParam("token[]", token)));

        Optional.ofNullable(params.getProgram())
                .filter(programs -> !programs.isEmpty())
                .ifPresent(programs -> programs.forEach(program ->
                        builder.queryParam("program[]", program)));

        Optional.ofNullable(params.getSort_by())
                .ifPresent(v -> builder.queryParam("sort_by", v));

        Optional.ofNullable(params.getPage())
                .ifPresent(v -> builder.queryParam("page", v));

        Optional.ofNullable(params.getPage_size())
                .ifPresent(v -> builder.queryParam("page_size", v.getValue()));

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TokenMarketResponse.class);
    }

    public TokenMarketInfoResponse getTokenMarketInfo(String marketAddress){
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/market/info")
                .queryParam("address", marketAddress);

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TokenMarketInfoResponse.class);
    }


        public WalletDefiActivityResponse getAccountDefiActivities(WalletDefiActivitiesParams activities) {
            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/account/defi/activities")
                    .queryParam("address", activities.getAddress());

            Optional.ofNullable(activities.getActivity_type())
                    .filter(activityTypes -> !activityTypes.isEmpty())
                    .ifPresent(activityTypes -> activityTypes.forEach(type ->
                            builder.queryParam("activity_type[]", type)));

            Optional.ofNullable(activities.getFrom())
                    .ifPresent(v -> builder.queryParam("from", v));

            Optional.ofNullable(activities.getPlatform())
                    .filter(platforms -> !platforms.isEmpty())
                    .ifPresent(platforms -> platforms.forEach(platform ->
                            builder.queryParam("platform[]", platform)));

            Optional.ofNullable(activities.getSource())
                    .filter(sources -> !sources.isEmpty())
                    .ifPresent(sources -> sources.forEach(source ->
                            builder.queryParam("source[]", source)));

            Optional.ofNullable(activities.getToken())
                    .ifPresent(v -> builder.queryParam("token", v));

            Optional.ofNullable(activities.getBlock_time())
                    .ifPresent(v -> builder.queryParam("block_time", v));

            Optional.ofNullable(activities.getPage())
                    .ifPresent(v -> builder.queryParam("page", v));

            Optional.ofNullable(activities.getPage_size())
                    .ifPresent(v -> builder.queryParam("page_size", v.getValue()));

            Optional.ofNullable(activities.getSort_by())
                    .ifPresent(v -> builder.queryParam("sort_by", v.getValue()));

            Optional.ofNullable(activities.getSort_order())
                    .ifPresent(v -> builder.queryParam("sort_order", v.getValue()));

            HttpHeaders headers = setupHeader();
            HttpEntity<String> entity = new HttpEntity<>(headers);

            return executeRequest(builder.build().toUri(), entity, WalletDefiActivityResponse.class);
        }

    public TransferResponse getAccountTransfers(AccTransfersParams transfers) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl("https://pro-api.solscan.io/v2.0/account/transfer")
                .queryParam("address", transfers.getAddress());

        Optional.ofNullable(transfers.getActivity_type())
                .ifPresent(v -> builder.queryParam("activity_type", v));

        Optional.ofNullable(transfers.getToken_account())
                .ifPresent(v -> builder.queryParam("token_account", v));

        Optional.ofNullable(transfers.getFrom())
                .ifPresent(v -> builder.queryParam("from", v));

        Optional.ofNullable(transfers.getTo())
                .ifPresent(v -> builder.queryParam("to", v));

        Optional.ofNullable(transfers.getToken())
                .ifPresent(v -> builder.queryParam("token", v));

        Optional.ofNullable(transfers.getExclude_amount_zero())
                .ifPresent(v -> builder.queryParam("exclude_amount_zero", v));

        Optional.ofNullable(transfers.getAmount())
                .filter(amounts -> !amounts.isEmpty())
                .ifPresent(amount -> amount.forEach(source ->
                        builder.queryParam("amount[]", source)));

        Optional.ofNullable(transfers.getBlock_time())
                .filter(blockTimes -> !blockTimes.isEmpty())
                .ifPresent(blockTimes -> blockTimes.forEach(blockTime ->
                        builder.queryParam("block_time[]", blockTime)));

        Optional.ofNullable(transfers.getFlow())
                .ifPresent(v -> builder.queryParam("flow", v.getValue()));

        Optional.ofNullable(transfers.getPage())
                .ifPresent(v -> builder.queryParam("page", v));

        Optional.ofNullable(transfers.getPage_size())
                .ifPresent(v -> builder.queryParam("page_size", v.getValue()));

        Optional.ofNullable(transfers.getSort_by())
                .ifPresent(v -> builder.queryParam("sort_by", v.getValue()));

        Optional.ofNullable(transfers.getSort_order())
                .ifPresent(v -> builder.queryParam("sort_order", v.getValue()));

        HttpHeaders headers = setupHeader();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return executeRequest(builder.build().toUri(), entity, TransferResponse.class);
    }

    private <T> T executeRequest(URI uri, HttpEntity<?> entity, Class<T> responseType) {
        return retryTemplate.execute(context -> {
            rateLimiter.acquire();

            ResponseEntity<T> response = restTemplate.exchange(
                    uri,
                    HttpMethod.GET,
                    entity,
                    responseType
            );

            return response.getBody();
        });
    }

    @NotNull
    private HttpHeaders setupHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("token", API_KEY);
        return headers;
    }

}
