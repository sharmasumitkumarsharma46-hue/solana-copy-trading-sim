package com.starter.solana.service.rabbitmq.message;

import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class GmgnScraperTaskMessage {
    private String id;
    private String walletAddress;
    private List<WalletPnlDataFilterCriteria> walletPnlDataFilterCriteriaList;
}
