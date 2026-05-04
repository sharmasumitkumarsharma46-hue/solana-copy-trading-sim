package com.starter.solana.service.solscan.service;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.TokenDefiActivitiesParams;
import com.starter.solana.service.solscan.response.TokenDefiActivityResponse;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.starter.solana.service.solscan.params.TokenDefiActivitiesParams.ActivityType.ACTIVITY_AGG_TOKEN_SWAP;
import static com.starter.solana.service.solscan.params.TokenDefiActivitiesParams.ActivityType.ACTIVITY_TOKEN_SWAP;

@Service
public class TokenDefiActivityService {
    private final SolscanService solscanService;
    private static final TokenDefiActivitiesParams.PageSize DEFAULT_PAGE_SIZE = TokenDefiActivitiesParams.PageSize.HUNDRED;

    public TokenDefiActivityService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public List<TokenDefiActivityResponse.ActivityData> getTokenDefiSwapActivity(
            String tokenAddress,
            long timestampFrom,
            long timestampTo,
            Double minValueUsd) {
        return getTokenDefiSwapActivity(TokenDefiActivityRequest.builder()
                .tokenAddress(tokenAddress)
                .timestampFrom(timestampFrom)
                .timestampTo(timestampTo)
                .minValueUsd(minValueUsd)
                .build());
    }

    public List<TokenDefiActivityResponse.ActivityData> getTokenDefiSwapActivity(
            String tokenAddress,
            long timestampFrom,
            long timestampTo) {
        return getTokenDefiSwapActivity(TokenDefiActivityRequest.builder()
                .tokenAddress(tokenAddress)
                .timestampFrom(timestampFrom)
                .timestampTo(timestampTo)
                .build());
    }

    public List<TokenDefiActivityResponse.ActivityData> getTokenDefiSwapActivity(
            String tokenAddress,
            int limit,
            Double minValueUsd) {
        return getTokenDefiSwapActivity(TokenDefiActivityRequest.builder()
                .tokenAddress(tokenAddress)
                .limit(limit)
                .minValueUsd(minValueUsd)
                .build());
    }

    public List<TokenDefiActivityResponse.ActivityData> getTokenDefiSwapActivity(
            String tokenAddress,
            int limit) {
        return getTokenDefiSwapActivity(TokenDefiActivityRequest.builder()
                .tokenAddress(tokenAddress)
                .limit(limit)
                .build());
    }

    private List<TokenDefiActivityResponse.ActivityData> getTokenDefiSwapActivity(TokenDefiActivityRequest request) {
        List<TokenDefiActivityResponse.ActivityData> allTransactions = new ArrayList<>();
        int currentPage = 1;

        while (true) {
            TokenDefiActivitiesParams params = buildParams(request, currentPage);
            TokenDefiActivityResponse response = solscanService.getTokenDefiActivities(params);

            List<TokenDefiActivityResponse.ActivityData> activityDataList = response.getData();
            if (activityDataList == null || activityDataList.isEmpty()) {
                break;
            }

            List<TokenDefiActivityResponse.ActivityData> filteredData = filterActivityData(
                    activityDataList,
                    request.minValueUsd()
            );

            allTransactions.addAll(filteredData);
            currentPage++;

            if (shouldBreakLoop(allTransactions, request.limit())) {
                break;
            }
        }

        return applyLimit(allTransactions, request.limit());
    }

    private TokenDefiActivitiesParams buildParams(
            TokenDefiActivityRequest request,
            int currentPage) {
        TokenDefiActivitiesParams.TokenDefiActivitiesParamsBuilder builder = TokenDefiActivitiesParams.builder()
                .page(currentPage)
                .page_size(DEFAULT_PAGE_SIZE)
                .address(request.tokenAddress())
                .activity_type(List.of(ACTIVITY_TOKEN_SWAP, ACTIVITY_AGG_TOKEN_SWAP));

        if (request.timestampFrom() != null && request.timestampTo() != null) {
            builder.block_time(List.of(request.timestampFrom(), request.timestampTo()));
        }

        return builder.build();
    }

    private List<TokenDefiActivityResponse.ActivityData> filterActivityData(
            List<TokenDefiActivityResponse.ActivityData> activityDataList,
            Double minValueUsd) {
        if (minValueUsd == null || minValueUsd <= 0) {
            return activityDataList;
        }

        return activityDataList.stream()
                .filter(activityData -> activityData.getValue() >= minValueUsd)
                .toList();
    }

    private boolean shouldBreakLoop(
            List<TokenDefiActivityResponse.ActivityData> allTransactions,
            Integer limit) {
        return limit != null && allTransactions.size() >= limit;
    }

    private List<TokenDefiActivityResponse.ActivityData> applyLimit(
            List<TokenDefiActivityResponse.ActivityData> transactions,
            Integer limit) {
        if (limit != null && transactions.size() > limit) {
            return transactions.subList(0, limit);
        }
        return transactions;
    }
}

@Builder
record TokenDefiActivityRequest(String tokenAddress,
                                Long timestampFrom,
                                Long timestampTo,
                                Double minValueUsd,
                                Integer limit) {
}