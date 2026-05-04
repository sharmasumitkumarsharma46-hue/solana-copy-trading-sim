package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.AccTransfersParams;
import com.starter.solana.service.solscan.response.TransferResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AccTransferService {

    private final SolscanService solscanService;

    @Value("${solscan.token.sol}")
    private String solToken;

    public AccTransferService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public List<TransferResponse.TransferData> getAccTransfers(String walletAddress, int limit) {
        List<TransferResponse.TransferData> allTransfers = new ArrayList<>();
        int currentPage = 1;
        AccTransfersParams.PageSize pageSize = getOptimalPageSize(limit);

        while (allTransfers.size() < limit) {
            AccTransfersParams params = AccTransfersParams.builder()
                    .address(walletAddress)
                    .activity_type(List.of(AccTransfersParams.ActivityType.ACTIVITY_SPL_TRANSFER))
                    .token(solToken)
                    .flow(AccTransfersParams.Flow.OUT)
                    .page(currentPage)
                    .page_size(pageSize)
                    .build();

            TransferResponse response = solscanService.getAccountTransfers(params);

            if (response.getData() == null || response.getData().isEmpty())
                break;

            allTransfers.addAll(response.getData());
            currentPage++;

            if (allTransfers.size() > limit) {
                allTransfers = allTransfers.subList(0, limit);
                break;
            }
        }

        return allTransfers;
    }

    private AccTransfersParams.PageSize getOptimalPageSize(int limit) {
        if (limit <= 10) return AccTransfersParams.PageSize.TEN;
        if (limit <= 20) return AccTransfersParams.PageSize.TWENTY;
        if (limit <= 30) return AccTransfersParams.PageSize.THIRTY;
        if (limit <= 40) return AccTransfersParams.PageSize.FORTY;
        if (limit <= 60) return AccTransfersParams.PageSize.SIXTY;
        return AccTransfersParams.PageSize.HUNDRED;
    }
}