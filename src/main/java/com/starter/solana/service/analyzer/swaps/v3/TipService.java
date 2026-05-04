package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.AccTransfersParams;
import com.starter.solana.service.solscan.response.TransactionDetailsResponse;
import com.starter.solana.service.solscan.response.TransferResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class TipService {
    private final List<String> jitoTipAddresses = List.of(
            "96gYZGLnJYVFmbjzopPSU6QiEV5fGqZNyN9nmNhvrZU5",
            "HFqU5x63VTqvQss8hp11i4wVV8bD44PvwucfZ2bU7gRe",
            "Cw8CFyM9FkoMi7K7Crf6HNQqf4uEMzpKw6QNghXLvLkY",
            "ADaUMid9yfUytqMBgopwjb2DTLSokTSzL1zt6iGPaS49",
            "DfXygSm4jCyNCybVYYK6DwvWqjKee8pbDmJGcLWNDXjh",
            "ADuUkR4vqLUMWXxW9gh6D6L8pMSawimctcNZ5pGwDcEt",
            "DttWaMuVvTiduZRnguLF7jNxTgiMBZ1hyAumKUiL2KRL",
            "3AVi9Tg9Uo68tJfuvoKvqKNWKkC5wPdSSdeBnizKZ6jT"
    );

    private final List<String> bloxRouteAddresses = List.of(
            "7ks326H4LbMVaUC8nW5FpC5EoAf5eK5pf4Dsx4HDQLpq",
            "HWEoBxYs7ssKuudEjzjmpfJVX7Dvi7wescFsVx2L5yoY",
            "CZCxCHVB23muAcV276Tad5scJnoTXij1ZGgub6uNo7BT",
            "GtDVvEpGHsWLcJzQzAxQpbCDUqcrfiBER482wRBhRSuH",
            "71hPXkKC7J1P1uAkBB15sn1fvHo37iQTWSunYWVufTdo",
            "9K3Kv3puVNoXjmoAMSCxyT2DKeXZpmNLpfh9D9TLpkJD",
            "BJNj2saY9sWBi6VxYkc3o4bSfRVRJ7dmLkLExDdhTLru",
            "5ArqiUYtUUyK9JBmGuXREzHXpyPDcskzNyFSjA7tbtLf",
            "6U1K9pkFFzGRNr2Nhdq5byJgWQ41BzJ6mZo1gwzLL9dt",
            "5EakciAvnMtpVJPifk9tSfrGbwiLCmg88C4fnhG5hrUw",
            "wcAhphuKnhsvJZprUBFB8fxmp7gHiHu57itXCKGSt7J",
            "FbaDSq19HPhYqD3ESJoi8HwBSHyUKdhDLckdtCXk6Lu9",
            "Byn5wFvNrAXsywL4ANdAirGqZp6vZsR5UABWJELEFhGd",
            "GLtD9Nu91i6VZj3PtZX1DvHA9TtiXeWqgEcfstaYcZYS"
    );

    private final List<String> nextBlockAddresses = List.of(
            "NextbLoCkVtMGcV47JzewQdvBpLqT9TxQFozQkN98pE",
            "NexTbLoCkWykbLuB1NkjXgFWkX9oAtcoagQegygXXA2",
            "NeXTBLoCKs9F1y5PJS9CKrFNNLU1keHW71rfh7KgA1X",
            "NexTBLockJYZ7QD7p2byrUa6df8ndV2WSd8GkbWqfbb",
            "neXtBLock1LeC67jYd1QdAa32kbVeubsfPNTJC1V5At",
            "nEXTBLockYgngeRmRrjDV31mGSekVPqZoMGhQEZtPVG",
            "NEXTbLoCkB51HpLBLojQfpyVAMorm3zzKg7w9NFdqid",
            "nextBLoCkPMgmG8ZgJtABeScP35qLa2AMCNKntAP7Xc"
    );

    private final SolscanService solscanService;

    @Value("${solscan.token.sol}")
    private String solToken;

    public TipService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }


    public BigDecimal findTip(TransactionDetailsResponse.TransactionData data) {
        try {
            BigDecimal solTip = findSolTipInsideTxData(data);
            if (solTip.compareTo(BigDecimal.ZERO) > 0) {
                return solTip;
            }
            return findSolTipFromTransfers(data);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private BigDecimal findSolTipInsideTxData(TransactionDetailsResponse.TransactionData data) {
        return data.getSolBalChange().stream()
                .filter(solBalChange ->
                        jitoTipAddresses.contains(solBalChange.getAddress()) ||
                        bloxRouteAddresses.contains(solBalChange.getAddress()) ||
                        nextBlockAddresses.contains(solBalChange.getAddress()))
                .findFirst()
                .map(TransactionDetailsResponse.SolBalanceChange::getChangeAmount)
                .map(changeAmount -> new BigDecimal(changeAmount).divide(BigDecimal.TEN.pow(9), 18, RoundingMode.HALF_UP))
                .map(BigDecimal::abs)
                .orElse(BigDecimal.ZERO);
    }

    private BigDecimal findSolTipFromTransfers(TransactionDetailsResponse.TransactionData data) {
        AccTransfersParams params = AccTransfersParams.builder()
                .address(data.getSigner().getFirst())
                .page_size(AccTransfersParams.PageSize.HUNDRED)
                .flow(AccTransfersParams.Flow.OUT)
                .token(solToken)
                .exclude_amount_zero(true)
                .block_time(List.of(data.getBlockTime() - 10, data.getBlockTime() + 10))
                .build();

        TransferResponse accountTransfers = solscanService.getAccountTransfers(params);

        return accountTransfers.getData().stream()
                .filter(transferData -> transferData.getBlock_time().equals(data.getBlockTime()))
                .findFirst()
                .map(TransferResponse.TransferData::getAmount)
                .map(amount -> new BigDecimal(amount).divide(BigDecimal.TEN.pow(9), 18, RoundingMode.HALF_UP))
                .orElse(BigDecimal.ZERO);
    }
}
