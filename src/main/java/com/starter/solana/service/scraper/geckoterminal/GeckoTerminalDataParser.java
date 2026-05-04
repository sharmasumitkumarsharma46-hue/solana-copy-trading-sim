package com.starter.solana.service.scraper.geckoterminal;

import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class GeckoTerminalDataParser {
    public static GeckoTerminalData parseRow(Element row) {
        GeckoTerminalData tokenData = new GeckoTerminalData();

        // Parse token info
        Element tokenInfoCell = row.selectFirst("td:first-child");
        String href = tokenInfoCell.selectFirst("a").attr("href");
        String poolAddress = href.substring(href.lastIndexOf("/") + 1);
        String tokenName = tokenInfoCell.selectFirst(".text-gray-200").text();
        String pairInfo = tokenInfoCell.selectFirst(".caption-1").text();

        // Parse other columns
        Elements cells = row.select("td");

        tokenData.setPoolAddress(poolAddress);
        tokenData.setTokenName(tokenName);
        tokenData.setPairInfo(pairInfo);
        tokenData.setPrice(parsePrice(cells.get(1)));
        tokenData.setAge(cells.get(2).text());
        tokenData.setTransactions(parseNumeric(cells.get(3).text()));
        tokenData.setPriceChange1h(parsePercentage(cells.get(4)));
        tokenData.setPriceChange6h(parsePercentage(cells.get(5)));
        tokenData.setPriceChange24h(parsePercentage(cells.get(6)));
        tokenData.setPriceChange7d(parsePercentage(cells.get(7)));
        tokenData.setVolume24h(parseAmount(cells.get(8)));
        tokenData.setVolume7d(parseAmount(cells.get(9)));
        tokenData.setLiquidity(parseAmount(cells.get(10)));
        tokenData.setFdv(parseAmount(cells.get(11)));

        return tokenData;
    }

    public static double parsePrice(Element cell) {
        String priceText = cell.text().replace("$", "").trim();
        try {
            return Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static double parsePercentage(Element cell) {
        String percentText = cell.text().replace("%", "").trim();
        try {
            return Double.parseDouble(percentText);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static long parseNumeric(String text) {
        String numericText = text.replaceAll("[^0-9]", "");
        try {
            return Long.parseLong(numericText);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    public static double parseAmount(Element cell) {
        String amountText = cell.text();
        if (amountText.equals("N/A")) {
            return 0.0;
        }

        amountText = amountText.replace("$", "").trim();
        double multiplier = 1.0;

        if (amountText.endsWith("K")) {
            multiplier = 1_000;
            amountText = amountText.replace("K", "");
        } else if (amountText.endsWith("M")) {
            multiplier = 1_000_000;
            amountText = amountText.replace("M", "");
        }

        try {
            return Double.parseDouble(amountText) * multiplier;
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

}
