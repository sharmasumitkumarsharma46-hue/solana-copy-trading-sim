package com.starter.solana.service.stats.dbotx.calc;

import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class BasicMetricsService {
    public BigDecimal totalVolume(List<DbotxTransaction> dbotxTransactions) {
        return dbotxTransactions.stream()
                .map(CalcUtil::getSolanaAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal count(List<DbotxTransaction> dbotxTransactions) {
        return BigDecimal.valueOf(dbotxTransactions.size());
    }

    public BigDecimal roi(List<DbotxTransaction> dbotxTransactions) {
        BigDecimal volume = totalVolume(dbotxTransactions);
        if (volume.compareTo(BigDecimal.ZERO) == 0)
            return BigDecimal.ZERO;

        BigDecimal pnl = pnl(dbotxTransactions);
        return pnl.multiply(new BigDecimal("100"))
                .divide(totalVolume(dbotxTransactions), 32, RoundingMode.HALF_UP);
    }

    public BigDecimal pnl(List<DbotxTransaction> dbotxTransactions) {
        BigDecimal totalBuy = dbotxTransactions.stream()
                .filter(transaction -> transaction.getType().equalsIgnoreCase("buy"))
                .map(CalcUtil::getSolanaAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalSell = dbotxTransactions.stream()
                .filter(transaction -> transaction.getType().equalsIgnoreCase("sell"))
                .map(CalcUtil::getSolanaAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalSell.subtract(totalBuy);
    }

}