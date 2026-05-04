package com.starter.solana.service.analyzer.fees;

import com.starter.solana.service.helius.feesToRefactor.TransactionDetails;
import com.starter.solana.service.helius.feesToRefactor.TransactionFormatter;
import com.starter.solana.service.helius.feesToRefactor.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class DbotxTransactionServiceTest {

    @Autowired
    TransactionService transactionService;

    @Autowired
    TransactionFormatter transactionFormatter;

    @Test
    void analyzeWallet() {
        String walletAddress = "6EWb6vr8emDhzMNgRhzcC9KHNN2p8z6uafR54ZeLAidG";
//        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
//        String walletAddress = "ycDDHgGFA1B8iPQhvKGfhF7vDqPt2MUeNB19cjaUibJ";

        List<TransactionDetails> transactionDetails = transactionService.analyzeWallet(walletAddress);
        String fees = transactionFormatter.formatTransactionsFees(transactionDetails);
        System.out.println(fees);
    }
}