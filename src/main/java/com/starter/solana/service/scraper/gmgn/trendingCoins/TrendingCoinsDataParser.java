package com.starter.solana.service.scraper.gmgn.trendingCoins;

public class TrendingCoinsDataParser {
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
        value = value.replaceAll("[^\\d.]", "");
        return value.isEmpty() ? 0.0 : Double.parseDouble(value);
    }

    public static boolean parseBoolean(String value) {
        return value.equalsIgnoreCase("yes");
    }

    public static int parseTimeToMinutes(String timeString) {
        int totalMinutes = 0;
        String[] timeParts = timeString.split("\\s+");

        for (String part : timeParts) {
            if (part.endsWith("d")) {
                int days = Integer.parseInt(part.substring(0, part.length() - 1));
                totalMinutes += days * 24 * 60;
            } else if (part.endsWith("h")) {
                int hours = Integer.parseInt(part.substring(0, part.length() - 1));
                totalMinutes += hours * 60;
            } else if (part.endsWith("m")) {
                int minutes = Integer.parseInt(part.substring(0, part.length() - 1));
                totalMinutes += minutes;
            }
        }

        return totalMinutes;
    }
}