package com.starter.solana.service.scraperV2.gmgn.ohlcv.service;

import lombok.Getter;

@Getter
public enum OhlcvResolution {
    ONE_SECOND("1s"),
    FIFTEEN_SECONDS("15s"),
    THIRTY_SECONDS("30s"),
    ONE_MINUTE("1m"),
    FIVE_MINUTES("5m"),
    FIFTEEN_MINUTES("15m"),
    ONE_HOUR("1h"),
    FOUR_HOURS("4h"),
    TWELVE_HOURS("12h"),
    ONE_DAY("1d"),;

    OhlcvResolution(String s) {
        value = s;
    }

    final String value;
}
