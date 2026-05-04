package com.starter.solana.service.scraper.gmgn.trendingCoins;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

import static com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinsDataParser.*;

@Slf4j
public class TrendingCoinsFetcher {
    public static List<TrendingCoinsData> fetchTrendingCoinsData(String html)  {
        List<TrendingCoinsData> dataList = new ArrayList<>();

        Document document = Jsoup.parse(html);
        Elements table = document.select(".g-table-container");
        Elements rows = table.select(".g-table-row");

        for (Element row : rows) {
            Elements cells = row.select(".g-table-cell");
            String tokenAddress = row.attr("data-row-key").replace("sol_", "");
            TrendingCoinsData trendingCoinsData = createTableRowData(tokenAddress, cells);
            dataList.add(trendingCoinsData);
        }

        log.info("Fetched {} trending coins", dataList.size());
        return dataList;
    }

    private static TrendingCoinsData createTableRowData(String address, Elements cells) {
        TrendingCoinsData trendingCoinsData = new TrendingCoinsData();
        trendingCoinsData.setAddress(address);

        int age = parseTimeToMinutes(cells.get(1).select(".css-x83h7, .css-155i11l").text());
        double liquidity = parseDoubleValue(cells.get(2).select(".css-di2fu").text());
        double mcap = parseDoubleValue(cells.get(2).select(".css-1t1eizr, .css-s1ez0t, .css-19yqi26, .css-ezulbk").text());
        double holders = parseDoubleValue(cells.get(4).select(".css-c8tje8, .css-1jkpxoh").text());
        int transactions = parseIntValue(cells.get(6).select(".css-xe0j2").text());
        int buyTransactions = parseIntValue(cells.get(6).select(".css-155i11l").text());
        int sellTransactions = parseIntValue(cells.get(6).select(".css-1dsqb00").text());
        double volume = parseDoubleValue(cells.get(7).select(".css-nxsojn, .css-1e617o2, .css-y39j6n").text());
        double price = parseDoubleValue(cells.get(8).select(".css-j6roxe").text());

        Element element10 = cells.get(12);
        boolean noMint = parseBoolean(element10.select(".css-1i27l4i .css-mxc1xz:nth-child(1) .css-toea2f").text());
        boolean blacklist = parseBoolean(element10.select(".css-1i27l4i .css-mxc1xz:nth-child(2) .css-toea2f").text());
        boolean burnt = parseBoolean(element10.select(".css-1i27l4i .css-mxc1xz:nth-child(3) .css-toea2f").text());
        double top10 = parsePercentageValue(element10.select(".css-1i27l4i .css-mxc1xz:nth-child(4) .css-6p3sh3").text());
        double insiders = parsePercentageValue(element10.select(".css-1i27l4i .css-mxc1xz:nth-child(5) .css-6p3sh3").text());

        trendingCoinsData.setAgeInMinutes(age);
        trendingCoinsData.setLiquidity(liquidity);
        trendingCoinsData.setMcap(mcap);
        trendingCoinsData.setHolders(holders);
        trendingCoinsData.setTransactions(transactions);
        trendingCoinsData.setBuyTransactions(buyTransactions);
        trendingCoinsData.setSellTransactions(sellTransactions);
        trendingCoinsData.setVolume(volume);
        trendingCoinsData.setPrice(price);
        trendingCoinsData.setNoMint(noMint);
        trendingCoinsData.setBlacklist(blacklist);
        trendingCoinsData.setBurnt(burnt);
        trendingCoinsData.setTop10(top10);
        trendingCoinsData.setInsiders(insiders);

        return trendingCoinsData;
    }

}
