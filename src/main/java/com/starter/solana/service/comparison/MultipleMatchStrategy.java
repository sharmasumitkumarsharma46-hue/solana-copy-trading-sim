package com.starter.solana.service.comparison;

public enum MultipleMatchStrategy {
    IGNORE,           // ignore transactions with multiple matches
    USE_FIRST,        // use only the first match
    USE_CLOSEST,      // use the most similar match (e.g. closest in time)
    REQUIRE_SINGLE    // throw error if not 1:1
}