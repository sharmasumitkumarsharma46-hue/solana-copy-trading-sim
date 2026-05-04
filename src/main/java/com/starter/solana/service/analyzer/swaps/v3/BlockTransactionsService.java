package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.BlockTransactionsParams;
import com.starter.solana.service.solscan.response.BlockTransactionsResponse;

import java.util.ArrayList;
import java.util.List;

public class BlockTransactionsService {

    private final SolscanService solscanService;

    public BlockTransactionsService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public List<BlockTransactionsResponse.Transaction> getAllBlockTransactions(Long blockNumber) {
        List<BlockTransactionsResponse.Transaction> allTransactions = new ArrayList<>();
        int currentPage = 1;
        BlockTransactionsParams.PageSize pageSize = BlockTransactionsParams.PageSize.HUNDRED;

        while (true) {
            BlockTransactionsParams params = BlockTransactionsParams.builder()
                    .block(blockNumber)
                    .page(currentPage)
                    .page_size(pageSize)
                    .build();

            BlockTransactionsResponse response = solscanService.getBlockTransactions(params);

            if (response.getData() == null || response.getData().getTransactions() == null || response.getData().getTransactions().isEmpty())
                break;

            allTransactions.addAll(response.getData().getTransactions());

            if (allTransactions.size() >= response.getData().getTotal())
                break;

            currentPage++;
        }

        return allTransactions;
    }
}