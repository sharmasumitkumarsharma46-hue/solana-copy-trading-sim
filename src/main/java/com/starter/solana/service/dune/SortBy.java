package com.starter.solana.service.dune;

import com.fasterxml.jackson.annotation.JsonValue;

public enum SortBy {
    REALIZED_PNL("pnl"),
    ROI_PERCENT("roi");

    private final String value;

    SortBy(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return this.value;
    }
}
