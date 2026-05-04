package com.starter.solana.service.stats.dbotx.calc;

import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FailedService {

    public BigDecimal failedTransactions(List<DbotxTransaction> dbotxTransactions) {
        if (dbotxTransactions == null || dbotxTransactions.isEmpty())
            return BigDecimal.ZERO;

        return BigDecimal.valueOf(
                dbotxTransactions.stream()
                        .filter(transaction -> transaction.getState().equalsIgnoreCase("fail"))
                        .count()
        );
    }

}

//         "state": "fail",
//         "errorCode": "E_PRIORITY_FEE",
//         "errorMessage": "It's possible that the priority fee is not enough, so your transaction hasn't been added to the blockchain.",
//
//         "state": "fail",
//         "errorCode": "E_PRIORITY_FEE",
//         "errorMessage": "It's possible that the priority fee is not enough, so your transaction hasn't been added to the blockchain.",
//
//         "errorCode": "E_OTHERS",
//         "errorMessage": "Pool liquidity out of range",
//         "skipReason": "LP_USD_OUT_OF_RANGE",
//
//         "errorCode": "E_OTHERS",
//         "errorMessage": "Token balance is not enough",
//         "skipReason": "TOKEN_BALANCE_NOT_ENOUGH",
//
//         "errorCode": "E_BALANCE_NOT_ENOUGH",
//         "errorMessage": "The balance is not enough.",
//
//         "errorCode": "E_OTHERS",
//         "errorMessage": "Token balance is not enough",
//         "skipReason": "TOKEN_BALANCE_NOT_ENOUGH",
//
//         "errorCode": "E_OTHERS",
//         "errorMessage": "Token market cap out of range",
//         "skipReason": "TOKEN_MC_OUT_OF_RANGE",
//
//         "state": "fail",
//         "errorCode": "E_OTHERS",
//         "errorMessage": "simulate:InstructionError\nProgram 675kPX9MHTjS2zt1qfr1NYHuzeLXfQM9H24wFSUt1Mp8 invoke [1]\nProgram log: ray_log: AwDKmjsAAAAAhon85IMBAAACAAAAAAAAAADKmjsAAAAACdMPThcAAACnhbOH+JQAAOvGC054AQAA\nProgram log: Error: exceeds desired slippage limit\nProgram 675kPX9MHTjS2zt1qfr1NYHuzeLXfQM9H24wFSUt1Mp8 consumed 16056 of 106921 compute units\nProgram 675kPX9MHTjS2zt1qfr1NYHuzeLXfQM9H24wFSUt1Mp8 failed: custom program error: 0x1e",
//
//         "state": "fail",
//         "errorCode": "E_OTHERS",
//         "errorMessage": "simulate:InstructionError\nProgram 675kPX9MHTjS2zt1qfr1NYHuzeLXfQM9H24wFSUt1Mp8 invoke [1]\nProgram log: ray_log: A9tk59hdAAAAaxAAAAAAAAACAAAAAAAAANtk59hdAAAAxK5jdmAAAAASAAAAAAAAAAgAAAAAAAAA\nProgram log: Error: exceeds desired slippage limit\nProgram 675kPX9MHTjS2zt1qfr1NYHuzeLXfQM9H24wFSUt1Mp8 consumed 16626 of 127423 compute units\nProgram 675kPX9MHTjS2zt1qfr1NYHuzeLXfQM9H24wFSUt1Mp8 failed: custom program error: 0x1e",
//