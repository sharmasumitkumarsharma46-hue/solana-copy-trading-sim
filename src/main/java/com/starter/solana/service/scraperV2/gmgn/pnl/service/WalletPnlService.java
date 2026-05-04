package com.starter.solana.service.scraperV2.gmgn.pnl.service;

import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlData;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WalletPnlService {

    private final ScrapingFacade<WalletPnlData, WalletPnlDataFilterCriteria> walletFacade;

    public WalletPnlService(ScrapingFacade<WalletPnlData, WalletPnlDataFilterCriteria> walletFacade) {
        this.walletFacade = walletFacade;
    }

    public List<WalletPnlData> filterWallet(String url, WalletPnlDataFilterCriteria criteria) {
        return walletFacade.scrapeData(url, criteria);
    }
}
