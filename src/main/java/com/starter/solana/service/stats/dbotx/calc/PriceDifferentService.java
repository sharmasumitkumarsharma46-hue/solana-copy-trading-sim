package com.starter.solana.service.stats.dbotx.calc;

import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.dbot.records.dto.TokenInfo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class PriceDifferentService {
    public BigDecimal buyAveragePriceDifferent(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return dbotxTransactions.stream()
                .filter(transaction -> transaction.getType().equalsIgnoreCase("buy"))
                .map(this::calculatePriceDifferent)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(new BigDecimal(dbotxTransactions.size()), 32, RoundingMode.HALF_UP);
    }

    public BigDecimal sellAveragePriceDifferent(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return dbotxTransactions.stream()
                .filter(transaction -> transaction.getType().equalsIgnoreCase("sell"))
                .map(this::calculatePriceDifferent)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(new BigDecimal(dbotxTransactions.size()), 32, RoundingMode.HALF_UP);
    }

    public BigDecimal maxPriceDifferent(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return dbotxTransactions.stream()
                .map(this::calculatePriceDifferent)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal minPriceDifferent(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return dbotxTransactions.stream()
                .map(this::calculatePriceDifferent)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal averagePriceDifferent(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return dbotxTransactions.stream()
                .map(this::calculatePriceDifferent)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(new BigDecimal(dbotxTransactions.size()), 32, RoundingMode.HALF_UP);
    }

    public BigDecimal weightedAveragePriceDifferent(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        BigDecimal totalWeight = BigDecimal.ZERO;
        BigDecimal weightedSum = BigDecimal.ZERO;

        for (DbotxTransaction dbotxTransaction : dbotxTransactions) {
            BigDecimal priceDiff = calculatePriceDifferent(dbotxTransaction);
            BigDecimal weight = CalcUtil.getSolanaAmount(dbotxTransaction);

            weightedSum = weightedSum.add(priceDiff.multiply(weight));
            totalWeight = totalWeight.add(weight);
        }

        return totalWeight.compareTo(BigDecimal.ZERO) > 0
                ? weightedSum.divide(totalWeight, 32, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
    }

    private BigDecimal calculatePriceDifferent(DbotxTransaction dbotxTransaction){
        boolean isBuyTx = dbotxTransaction.getType().equalsIgnoreCase("buy");

        BigDecimal myPrice = calculatePrice(dbotxTransaction.getSend(), dbotxTransaction.getReceive(), isBuyTx);
        BigDecimal hisPrice = calculatePrice(dbotxTransaction.getFollow().getSend(), dbotxTransaction.getFollow().getReceive(), isBuyTx);

        if (isBuyTx)
            return hisPrice.subtract(myPrice)
                    .divide(hisPrice, 32, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"));
        else
            return myPrice.subtract(hisPrice)
                    .divide(hisPrice, 32, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"));
    }

    private BigDecimal calculatePrice(TokenInfo send, TokenInfo receive) {
        BigDecimal sendAmount = new BigDecimal(send.getAmount())
                .divide(new BigDecimal(send.getInfo().getDecimals()), 32, RoundingMode.HALF_UP);

        BigDecimal receiveAmount = new BigDecimal(receive.getAmount())
                .divide(new BigDecimal(receive.getInfo().getDecimals()), 32, RoundingMode.HALF_UP);

        return sendAmount.divide(receiveAmount, 32, RoundingMode.HALF_UP);
    }

    private BigDecimal calculatePrice(TokenInfo send, TokenInfo receive, boolean isBuyTx) {
        BigDecimal sendAmount = new BigDecimal(send.getAmount())
                .divide(new BigDecimal(send.getInfo().getDecimals()), 32, RoundingMode.HALF_UP);

        BigDecimal receiveAmount = new BigDecimal(receive.getAmount())
                .divide(new BigDecimal(receive.getInfo().getDecimals()), 32, RoundingMode.HALF_UP);

        return isBuyTx
                ? sendAmount.divide(receiveAmount, 32, RoundingMode.HALF_UP)
                : receiveAmount.divide(sendAmount, 32, RoundingMode.HALF_UP);
    }
}
