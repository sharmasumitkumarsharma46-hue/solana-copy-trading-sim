package com.starter.solana.service.stats.dbotx.calc;

import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TimeService {

    public BigDecimal calculateAverageTimeDifference(List<DbotxTransaction> dbotxTransactions) {
        throw new RuntimeException("Not yet implemented, waiting for dbotx to implement");
    }

    public BigDecimal calculateAverageBlockDifference(List<DbotxTransaction> dbotxTransactions) {
        throw new RuntimeException("Not yet implemented, waiting for dbotx to implement");
    }
}
