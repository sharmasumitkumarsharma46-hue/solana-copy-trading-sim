package com.starter.solana.service.scraperV2.gmgn.pnl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WalletPnlResponse {
    private int code;
    private String msg;
    private WalletPnlData data;
}