package com.starter.solana.service.comparison;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class WalletCompareParams {
    private Long fromTimestamp;
    private Long toTimestamp;
    private String copyingWallet;
    private String copiedWallet;
    private Integer copyingWalletTxLimit;
    private Integer copiedWalletTxLimit;
    private Integer maxTimeDifference;
    private Integer maxBlockDifference;
    private Double buyTolerance;
    private Double sellTolerance;
    private Double buyFee;
    private Double sellFee;
    private Double transactionRatio;
    private MultipleMatchStrategy multipleMatchStrategy;
}
