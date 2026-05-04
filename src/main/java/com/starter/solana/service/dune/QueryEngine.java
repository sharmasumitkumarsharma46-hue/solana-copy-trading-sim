package com.starter.solana.service.dune;

import com.fasterxml.jackson.annotation.JsonValue;

public enum QueryEngine {
    MEDIUM("medium"),
    LARGE("large");

    private final String value;

    QueryEngine(String value) {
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
