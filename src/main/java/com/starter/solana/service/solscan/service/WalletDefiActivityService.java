package com.starter.solana.service.solscan.service;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.WalletDefiActivitiesParams;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import lombok.Builder;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.starter.solana.service.solscan.params.WalletDefiActivitiesParams.ActivityType.ACTIVITY_AGG_TOKEN_SWAP;
import static com.starter.solana.service.solscan.params.WalletDefiActivitiesParams.ActivityType.ACTIVITY_TOKEN_SWAP;


@Service
public class WalletDefiActivityService {
    private final SolscanService solscanService;
    private static final WalletDefiActivitiesParams.PageSize DEFAULT_PAGE_SIZE = WalletDefiActivitiesParams.PageSize.HUNDRED;

    public WalletDefiActivityService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public List<WalletDefiActivityResponse.ActivityData> getWalletDefiSwapActivity(
            String walletAddress,
            long timestampFrom,
            long timestampTo,
            Double minValueUsd) {
        return getWalletDefiSwapActivity(WalletDefiActivityRequest.builder()
                .walletAddress(walletAddress)
                .timestampFrom(timestampFrom)
                .timestampTo(timestampTo)
                .minValueUsd(minValueUsd)
                .build());
    }

    public List<WalletDefiActivityResponse.ActivityData> getWalletDefiSwapActivity(
            String walletAddress,
            long timestampFrom,
            long timestampTo) {
        return getWalletDefiSwapActivity(WalletDefiActivityRequest.builder()
                .walletAddress(walletAddress)
                .timestampFrom(timestampFrom)
                .timestampTo(timestampTo)
                .build());
    }

    public List<WalletDefiActivityResponse.ActivityData> getWalletDefiSwapActivity(
            String walletAddress,
            int limit,
            Double minValueUsd) {
        return getWalletDefiSwapActivity(WalletDefiActivityRequest.builder()
                .walletAddress(walletAddress)
                .limit(limit)
                .minValueUsd(minValueUsd)
                .build());
    }

    public List<WalletDefiActivityResponse.ActivityData> getWalletDefiSwapActivity(
            String walletAddress,
            int limit) {
        return getWalletDefiSwapActivity(WalletDefiActivityRequest.builder()
                .walletAddress(walletAddress)
                .limit(limit)
                .build());
    }

    private List<WalletDefiActivityResponse.ActivityData> getWalletDefiSwapActivity(WalletDefiActivityRequest request) {
        List<WalletDefiActivityResponse.ActivityData> allTransactions = new ArrayList<>();
        int currentPage = 1;

        while (true) {
            WalletDefiActivitiesParams params = buildParams(request, currentPage);
            WalletDefiActivityResponse response = solscanService.getAccountDefiActivities(params);

            List<WalletDefiActivityResponse.ActivityData> activityDataList = response.getData();
            if (activityDataList == null || activityDataList.isEmpty()) {
                break;
            }

            List<WalletDefiActivityResponse.ActivityData> filteredData = filterActivityData(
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

    private WalletDefiActivitiesParams buildParams(
            WalletDefiActivityRequest request,
            int currentPage) {
        WalletDefiActivitiesParams.WalletDefiActivitiesParamsBuilder builder = WalletDefiActivitiesParams.builder()
                .page(currentPage)
                .page_size(DEFAULT_PAGE_SIZE)
                .address(request.walletAddress())
                .activity_type(List.of(ACTIVITY_TOKEN_SWAP, ACTIVITY_AGG_TOKEN_SWAP));

        if (request.timestampFrom() != null && request.timestampTo() != null) {
            builder.block_time(List.of(request.timestampFrom(), request.timestampTo()));
        }

        return builder.build();
    }

    private List<WalletDefiActivityResponse.ActivityData> filterActivityData(
            List<WalletDefiActivityResponse.ActivityData> activityDataList,
            Double minValueUsd) {
        if (minValueUsd == null || minValueUsd <= 0) {
            return activityDataList;
        }

        return activityDataList.stream()
                .filter(activityData -> activityData.getValue() >= minValueUsd)
                .toList();
    }

    private boolean shouldBreakLoop(
            List<WalletDefiActivityResponse.ActivityData> allTransactions,
            Integer limit) {
        return limit != null && allTransactions.size() >= limit;
    }

    private List<WalletDefiActivityResponse.ActivityData> applyLimit(
            List<WalletDefiActivityResponse.ActivityData> transactions,
            Integer limit) {
        if (limit != null && transactions.size() > limit) {
            return transactions.subList(0, limit);
        }
        return transactions;
    }
}


@Builder
record WalletDefiActivityRequest(
        String walletAddress,
        Long timestampFrom,
        Long timestampTo,
        Double minValueUsd,
        Integer limit
) {}