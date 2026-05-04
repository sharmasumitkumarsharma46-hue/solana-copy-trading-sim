package com.starter.solana.service.scraper.gmgn.topTraders;

public class TopTradersDataParser {
    public static double parseDouble(String value) {
        if (value == null || value.isEmpty()) {
            return 0.0;
        }
        String cleanedValue = value.replace("$", "").replace(",", "").replace("%", "");
        try {
            return Double.parseDouble(cleanedValue);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static double parseDoubleWithMultiplier(String value) {
        if (value == null || value.isEmpty()) {
            return 0.0;
        }
        String cleanedValue = value.replace("$", "").replace(",", "");
        double multiplier = 1.0;
        if (cleanedValue.endsWith("K")) {
            multiplier = 1000.0;
            cleanedValue = cleanedValue.substring(0, cleanedValue.length() - 1);
        }
        try {
            return Double.parseDouble(cleanedValue) * multiplier;
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static int parseInt(String value) {
        if (value == null || value.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static int parseTimeAgo(String value) {
        if (value == null || value.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        String cleanedValue = value.toLowerCase().replace("about", "").trim();
        if (cleanedValue.contains("minute")) {
            return parseInt(cleanedValue.split(" ")[0]);
        } else if (cleanedValue.contains("hour")) {
            return parseInt(cleanedValue.split(" ")[0]) * 60;
        } else if (cleanedValue.contains("day")) {
            return parseInt(cleanedValue.split(" ")[0]) * 1440;
        }
        return Integer.MAX_VALUE;
    }
}