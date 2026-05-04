package com.starter.solana.service.scraper.gmgn.pumpCoin;

public class PumpCoinDataParser {
    public static double parseDoubleValue(String value) {
        if (value.isEmpty()) {
            return 0.0;
        }
        value = value.replaceAll("[^\\d.KM]", "");
        double number;
        if (value.endsWith("K")) {
            number = Double.parseDouble(value.substring(0, value.length() - 1)) * 1000;
        } else if (value.endsWith("M")) {
            number = Double.parseDouble(value.substring(0, value.length() - 1)) * 1000000;
        } else {
            number = Double.parseDouble(value);
        }
        return number;
    }

    public static int parseIntValue(String value) {
        value = value.replaceAll("\\D", "");
        return value.isEmpty() ? 0 : Integer.parseInt(value);
    }

    public static double parsePercentageValue(String value) {
        value = value.replaceAll("[^\\d.-]", "");
        return value.isEmpty() ? 0.0 : Double.parseDouble(value);
    }
}