package com.starter.solana.service.stats.calc;

import com.starter.solana.service.dbot.records.dto.Follow;
import com.starter.solana.service.dbot.records.dto.TokenDetails;
import com.starter.solana.service.dbot.records.dto.TokenInfo;
import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.stats.dbotx.calc.PriceDifferentService;
import org.junit.jupiter.api.Test;

import java.util.List;

class PriceDifferentServiceTest {

    PriceDifferentService priceDifferentService = new PriceDifferentService();

    @Test
    void buyAveragePriceDifferent() {

        TokenDetails details = TokenDetails.builder().decimals(2).build();

        DbotxTransaction buy = DbotxTransaction.builder()
                .send(new TokenInfo("10", details))
                .receive(new TokenInfo("20", details))
                .follow(new Follow(
                        "0x123",
                        new TokenInfo("10", details),
                        new TokenInfo("20", details)))
                .type("buy")
                .build();

        priceDifferentService.buyAveragePriceDifferent(List.of(buy));
    }

    @Test
    void sellAveragePriceDifferent() {
    }
}