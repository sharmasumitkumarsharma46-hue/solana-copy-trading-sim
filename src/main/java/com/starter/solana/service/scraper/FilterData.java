package com.starter.solana.service.scraper;

import java.util.List;
import java.util.function.Predicate;

public interface FilterData {
     public static <T> List<T> filter(List<T> dataList, List<Predicate<T>> predicates) {
        return dataList.stream()
                .filter(predicates.stream().reduce(x -> true, Predicate::and))
                .toList();
    }
}
