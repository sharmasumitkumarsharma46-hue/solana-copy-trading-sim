package com.starter.solana.service.analyzer.fees;

import com.starter.solana.service.helius.feesToRefactor.HeliusServiceOld;
import com.starter.solana.service.helius.feesToRefactor.dto.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class HeliusSwapServiceTest {

    @Autowired
    HeliusServiceOld heliusServiceOld;

    @Test
    void getTransactions() {
        String address = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
        List<Transaction> transactions = heliusServiceOld.getTransactions(address);
        System.out.println(transactions);
    }
}