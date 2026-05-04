package com.starter.solana.service.stats.solscan.calc;

import com.starter.solana.service.comparison.MatchedTransaction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class TransactionMetricsCalculator {

    @Value("${solscan.token.sol}")
    public String sol;

    @Value("${solscan.token.wsol}")
    public String wsol;

    public BigDecimal calculateCount(List<MatchedTransaction> transactions) {
        return BigDecimal.valueOf(transactions.size());

    }
    public BigDecimal calculateTotalVolume(List<MatchedTransaction> transactions) {
        return transactions.stream()
                .map(this::getSolAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isBuyDirection(String sendToken, String receiveToken) {
        if (sendToken.equalsIgnoreCase(sol) || sendToken.equalsIgnoreCase(wsol))
            return true;
        else if (receiveToken.equalsIgnoreCase(sol) || receiveToken.equalsIgnoreCase(wsol))
            return false;
        else
            throw new RuntimeException("Invalid token pair: swap does not involve SOL or WSOL");
    }

    public BigDecimal getSolAmount(MatchedTransaction matchedTransaction) {
        String sendToken = matchedTransaction.getCopyingActivity().getRouters().getToken1();
        String receivedToken = matchedTransaction.getCopyingActivity().getRouters().getToken2();

        boolean buyDirection = isBuyDirection(sendToken, receivedToken);

        if (buyDirection) {
            Long amount1 = matchedTransaction.getCopyingActivity().getRouters().getAmount1();
            Integer token1Decimals = matchedTransaction.getCopyingActivity().getRouters().getToken1_decimals();
            return new BigDecimal(amount1)
                    .divide(BigDecimal.TEN.pow(token1Decimals), 32, RoundingMode.HALF_UP);
        }
        else {
            Long amount2 = matchedTransaction.getCopyingActivity().getRouters().getAmount2();
            Integer token2Decimals = matchedTransaction.getCopyingActivity().getRouters().getToken2_decimals();
            return new BigDecimal(amount2)
                    .divide(BigDecimal.TEN.pow(token2Decimals), 32, RoundingMode.HALF_UP);
        }
    }


}
