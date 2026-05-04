package com.starter.solana.service.scraper.gmgn.pumpCoin;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

import static com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinDataParser.*;

@Slf4j
public class PumpCoinFetcher {

    private PumpCoinFetcher() {
    }

    public static List<PumpCoinData> fetchPumpCoinsData(String html) {
        List<PumpCoinData> dataList = new ArrayList<>();

        Document document = Jsoup.parse(html);
        Elements table = document.select(".g-table-container");
        Elements rows = table.select(".g-table-row");

        for (Element row : rows) {
            Elements cells = row.select(".g-table-cell");
            String tokenAddress = row.attr("data-row-key").replace("sol_", "");
            PumpCoinData pumpCoinData = createTableRowData(tokenAddress, cells);
            dataList.add(pumpCoinData);
        }

        log.info("Fetched {} pump coins", dataList.size());
        return dataList;
    }

    private static PumpCoinData createTableRowData(String address, Elements cells) {
        PumpCoinData pumpCoinData = new PumpCoinData();
        pumpCoinData.setAddress(address);

        int rank = parseIntValue(cells.get(0).select(".css-di2fu").text());
        double volume = parseDoubleValue(cells.get(2).select(".css-xe0j2").text());
        double buyVolume = parseDoubleValue(cells.get(3).select(".css-155i11l").text());
        int buyTransactions = parseIntValue(cells.get(4).select(".css-155i11l").text());
        double sellVolume = parseDoubleValue(cells.get(5).select(".css-1dsqb00").text());
        int sellTransactions = parseIntValue(cells.get(6).select(".css-1dsqb00").text());
        double volumeIncrease = parsePercentageValue(cells.get(7).select(".css-1jkpxoh").text());
        double price = parseDoubleValue(cells.get(8).select(".css-x83h7, .css-1xdhyk6").text());
        double priceIncrease = parsePercentageValue(cells.get(9).select(".css-1jkpxoh, .css-1nh9lk8").text());

        pumpCoinData.setRank(rank);
        pumpCoinData.setVolume(volume);
        pumpCoinData.setBuyVolume(buyVolume);
        pumpCoinData.setBuyTransactions(buyTransactions);
        pumpCoinData.setSellVolume(sellVolume);
        pumpCoinData.setSellTransactions(sellTransactions);
        pumpCoinData.setVolumeIncrease(volumeIncrease);
        pumpCoinData.setPrice(price);
        pumpCoinData.setPriceIncrease(priceIncrease);

        return pumpCoinData;
    }
}
