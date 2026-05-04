package com.starter.solana.service.app.collector;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.fasterxml.jackson.databind.type.LogicalType.Collection;

@Component
@Slf4j
public class TokenDataCollector {
    private final Map<DataSource, TokenCollectionStrategy> collectionStrategies;

    public TokenDataCollector(List<TokenCollectionStrategy> strategies) {
        this.collectionStrategies = strategies.stream()
                .collect(Collectors.toMap(TokenCollectionStrategy::getSource, Function.identity()));
    }

    public List<String> collectFromSource(DataSource source) {
        TokenCollectionStrategy strategy = collectionStrategies.get(source);
        if (strategy == null) {
            throw new UnsupportedOperationException("Unsupported data source: " + source);
        }
        return strategy.collect();
    }
}
