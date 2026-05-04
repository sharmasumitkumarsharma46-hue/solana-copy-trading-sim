package com.starter.solana.service.stats.dbotx.calc;

import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.dbot.task.dto.Task;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class CostService {

    public BigDecimal gasFeesCost(List<DbotxTransaction> dbotxTransactions, double buyPriorityFee, double sellPriorityFee) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        BigDecimal buyPriorityFeeWrapped = BigDecimal.valueOf(buyPriorityFee);
        BigDecimal sellPriorityFeeWrapped = BigDecimal.valueOf(sellPriorityFee);

        return dbotxTransactions.stream()
                .map(transaction -> transaction.getType().equalsIgnoreCase("buy") ?
                        buyPriorityFeeWrapped : sellPriorityFeeWrapped)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(32, RoundingMode.HALF_UP);
    }

    public BigDecimal platformFeesCost(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return dbotxTransactions.stream()
                .map(DbotxTransaction::getDbotFeeRate)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
