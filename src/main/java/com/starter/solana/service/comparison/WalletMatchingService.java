package com.starter.solana.service.comparison;

import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import com.starter.solana.service.stats.solscan.calc.TransactionMetricsCalculator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
public class WalletMatchingService {
    private TransactionMetricsCalculator transactionMetricsCalculator;

    @Value("${solscan.token.sol}")
    private String sol;

    @Value("${solscan.token.wsol}")
    private String wsol;

    public WalletMatchingService(TransactionMetricsCalculator transactionMetricsCalculator) {
        this.transactionMetricsCalculator = transactionMetricsCalculator;
    }

    public List<PossibleMatchedTransaction> matchTransactions(
            List<WalletDefiActivityResponse.ActivityData> copyingActivities,
            List<WalletDefiActivityResponse.ActivityData> copiedActivities,
            WalletCompareParams params) {
        List<PossibleMatchedTransaction> matches = new ArrayList<>();

        for (WalletDefiActivityResponse.ActivityData copyingActivity : copyingActivities) {
            List<WalletDefiActivityResponse.ActivityData> matchingActivities = copiedActivities.stream()
                    .filter(copiedActivity -> isMatching(copyingActivity, copiedActivity, params))
                    .collect(Collectors.toList());

            if (!matchingActivities.isEmpty()) {
                matches.add(new PossibleMatchedTransaction(copyingActivity, matchingActivities));
            }
        }

        return matches;
    }

    public boolean isMatching(WalletDefiActivityResponse.ActivityData copying, WalletDefiActivityResponse.ActivityData copied, WalletCompareParams params) {
        try {
            boolean similarTime = isSimilarTime(copying.getBlock_time(), copied.getBlock_time(), params.getMaxTimeDifference());
            boolean similarBlock = isSimilarBlock(copying.getBlock_id(), copied.getBlock_id(), params.getMaxBlockDifference());

            if (Objects.equals(copying.getTrans_id(), "3awx4PYwuShqV5bmgvzY8HdvevytKFWe12TyqTRt4mZqDactdr2vKNRr75RyRBDC1s9zZHcF2cPwpRiUQGj6L8B7") &&
                Objects.equals(copied.getTrans_id(), "3f59GxTpP4T2voaei2MiHkn62DPfUS8aApUnNhQRkt7tp94mN29V8eGj6hJ27zapHU6ByeqnHpfJfFcHKhdhtn4E"))
            {
                System.out.printf("Wait here");
            }


            boolean sameTokens =
                            copying.getRouters().getToken1().equals(copied.getRouters().getToken1()) &&
                            copying.getRouters().getToken2().equals(copied.getRouters().getToken2());

            boolean isCopyingBuy = transactionMetricsCalculator.isBuyDirection(copying.getRouters().getToken1(), copying.getRouters().getToken2());
            boolean isCopiedBuy = transactionMetricsCalculator.isBuyDirection(copied.getRouters().getToken1(), copied.getRouters().getToken2());
            boolean sameDirection = isCopyingBuy == isCopiedBuy;

            boolean similarSendAmount;
            boolean similarReceiveAmount;

            if (isCopyingBuy) {
                similarSendAmount = isSimilarAmount(copying.getRouters().getAmount1(), copied.getRouters().getAmount1(), params.getBuyTolerance(), params.getTransactionRatio());
                similarReceiveAmount = isSimilarAmount(copying.getRouters().getAmount2(), copied.getRouters().getAmount2(), params.getBuyTolerance(), params.getTransactionRatio());
            }
            else {
                similarSendAmount = isSimilarAmount(copying.getRouters().getAmount1(), copied.getRouters().getAmount1(), params.getSellTolerance(), params.getTransactionRatio());
                similarReceiveAmount = isSimilarAmount(copying.getRouters().getAmount2(), copied.getRouters().getAmount2(), params.getSellTolerance(), params.getTransactionRatio());
            }

            return similarTime && similarBlock && sameTokens && sameDirection && similarSendAmount && similarReceiveAmount;
        } catch (Exception e) {
            log.error("Error comparing transactions: {}", e.getMessage());
            return false;
        }

    }

    private boolean isSimilarAmount(Long copyingAmount, Long copiedAmount, double tolerance, double ratio) {
        if (copyingAmount == null || copiedAmount == null || copyingAmount == 0L || copiedAmount == 0L)
            return false;

        BigDecimal bd1 = BigDecimal.valueOf(copyingAmount);
        BigDecimal bd2 = BigDecimal.valueOf(copiedAmount);

        bd2 = bd2.multiply(BigDecimal.valueOf(ratio));

        BigDecimal difference = bd1.subtract(bd2).abs();
        BigDecimal average = bd1.add(bd2).divide(BigDecimal.valueOf(2), RoundingMode.HALF_UP);

        try {
            BigDecimal relativeError = difference.divide(average, 8, RoundingMode.HALF_UP);
            return relativeError.compareTo(BigDecimal.valueOf(tolerance)) <= 0;
        } catch (ArithmeticException e) {
            log.error("Error calculating relative error: {}", e.getMessage());
            return false;
        }
    }

    private boolean isSimilarTime(long time1, long time2, long maxTimeDifference) {
        long timeDiff = Math.abs(time1 - time2);
        return timeDiff <= maxTimeDifference;
    }

    private boolean isSimilarBlock(long block1, long block2, long maxBlockDifference) {
        long blockDiff = Math.abs(block1 - block2);
        return blockDiff <= maxBlockDifference;
    }

}
