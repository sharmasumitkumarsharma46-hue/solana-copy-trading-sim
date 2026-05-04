package com.starter.solana.service.app.collector;

import java.util.List;

public interface TokenCollectionStrategy {
    DataSource getSource();
    List<String> collect();
}