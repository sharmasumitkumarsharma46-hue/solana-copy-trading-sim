package com.starter.solana.service.stats.dbotx.calc;

import com.starter.solana.service.dbot.records.dto.TokenInfo;
import com.starter.solana.service.dbot.records.dto.DbotxTransaction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalcUtil {

    public static BigDecimal getSolanaAmount(DbotxTransaction dbotxTransaction) {
        boolean isBuyTx = dbotxTransaction.getType().equalsIgnoreCase("buy");
        TokenInfo solanaInfo = isBuyTx ? dbotxTransaction.getSend() : dbotxTransaction.getReceive();

        return new BigDecimal(solanaInfo.getAmount())
                .divide(BigDecimal.TEN.pow(solanaInfo.getInfo().getDecimals()), 32, RoundingMode.HALF_UP);
    }
}
