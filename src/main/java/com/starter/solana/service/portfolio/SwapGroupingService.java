package com.starter.solana.service.portfolio;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SwapGroupingService {
    public static Map<String, List<PortfolioSwapTransaction>> groupAllSwapsByToken(List<PortfolioSwapTransaction> swaps) {
        Map<String, List<PortfolioSwapTransaction>> unsortedMap = swaps.stream()
                .collect(Collectors.groupingBy(
                        swap -> swap.getDirection() == PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN
                                ? swap.getToTokenAddress()
                                : swap.getFromTokenAddress(),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
                                        .collect(Collectors.toList())
                        )
                ));

        return unsortedMap.entrySet()
                .stream()
                .sorted(Comparator.comparing(entry ->
                        entry.getValue().getLast().getBlockTimestampSec()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public static Map<String, List<PortfolioSwapTransaction>> groupBuySwapsByToken(List<PortfolioSwapTransaction> swaps) {
        Map<String, List<PortfolioSwapTransaction>> unsortedMap = swaps.stream()
                .filter(swap -> swap.getDirection() == PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN)
                .collect(Collectors.groupingBy(
                        PortfolioSwapTransaction::getToTokenAddress,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
                                        .collect(Collectors.toList())
                        )
                ));

        return unsortedMap.entrySet()
                .stream()
                .sorted(Comparator.comparing(entry ->
                        entry.getValue().getLast().getBlockTimestampSec()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }


}
