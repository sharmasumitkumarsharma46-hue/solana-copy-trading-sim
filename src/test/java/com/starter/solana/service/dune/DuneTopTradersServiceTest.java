package com.starter.solana.service.dune;

import com.starter.solana.service.dune.dto.ExecutionStatusResponse;
import com.starter.solana.service.dune.dto.QueryExecutionResponse;
import com.starter.solana.service.dune.dto.query.ExecutionResultResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DuneTopTradersServiceTest {

    @Autowired
    DuneTopTradersService duneTopTradersService;

    @Test
    void executeQueryAndWaitForResult() {
        String tokenAddress = "Es34Zuxeb1q1EacYHiHTAvjpxFv8kiPTk7YeR67dpump";

        TopTradersQueryParameters params = TopTradersQueryParameters.builder()
                .build();

        ExecutionResultResponse executionResultResponse = duneTopTradersService.executeQueryAndWaitForResult(params);

        System.out.println(executionResultResponse);
    }

    @Test
    void findTopTraders() {
        String tokenAddress = "2v7N4g9WKia9bgCiZ5Z331My3acDp29QNWYqv3cApump";

        TopTradersQueryParameters params = TopTradersQueryParameters.builder()
                .build();

        QueryExecutionResponse topTraders = duneTopTradersService.findTopTraders(params);

        System.out.println(topTraders.getExecutionId());
    }

    @Test
    void getStatus() {
        String executionId = "01JJD2HN8X0A5GDBAXPZYDWFNT";
        ExecutionStatusResponse status = duneTopTradersService.getStatus(executionId);
        System.out.println(status);
    }

    @Test
    void getResult() {
        String executionId = "01JJD2HN8X0A5GDBAXPZYDWFNT";
        ExecutionResultResponse result = duneTopTradersService.getResult(executionId);
        System.out.println(result);
    }

}