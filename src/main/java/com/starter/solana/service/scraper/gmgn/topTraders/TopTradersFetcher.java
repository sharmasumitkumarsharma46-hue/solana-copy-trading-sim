package com.starter.solana.service.scraper.gmgn.topTraders;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

// https://gmgn.ai/defi/quotation/v1/tokens/top_traders/sol/Fd3uiMB9eXgGFTxjwqTuMKuYmyqkNhNQv3ZXHnkmpump?orderby=buy_volume_cur&direction=asc
// https://gmgn.ai/defi/quotation/v1/rank/sol/swaps/1h?orderby=liquidity&direction=desc&filters[]=renounced&filters[]=frozen&min_liquidity=20000

// https://gmgn.ai/api/v1/token_kline/sol/63LfDmNb3MQ8mw9MtZ2To9bEA2M71kZUUGq5tiJxcqj9?resolution=15m&from=1735556400&to=1735851854
// https://app.geckoterminal.com/api/p1/candlesticks/169032363/6097184?resolution=15&from_timestamp=1735554917&to_timestamp=1735851017&for_update=false&count_back=329&currency=usd&is_inverted=false

@Slf4j
public class TopTradersFetcher {
    public static List<TopTradersData> fetchTopTradersData(String html) {
        List<TopTradersData> dataList = new ArrayList<>();

        Document document = Jsoup.parse(html);

        Elements rows = document.select("div[role=row].ag-row");

//        Elements table = document.select(".css-1o2kb31");
//        Elements table = document.select(".css-111gkpd");
//        Elements rows = table.select("tr.g-table-row");

        if (rows.isEmpty()) {
            throw new IllegalStateException("No rows found in the top traders table");
        }

        for (Element row : rows) {
            String rowKey = row.attr("data-row-key");
            Elements cells = row.select("td.g-table-cell");
            TopTradersData rowData = createTableRowData(rowKey, cells);
            dataList.add(rowData);
        }

        log.info("Fetched {} top traders", dataList.size());
        return dataList;
    }

    private static TopTradersData createTableRowData(String address, Elements cells) {
        TopTradersData rowData = new TopTradersData();
        rowData.setAddress(address);
        rowData.setBalance(cells.get(1).select("div > div:first-child").text());
        rowData.setBought(cells.get(3).select(".css-sd6mqy").text());
        rowData.setSold(cells.get(4).select(".css-1lgykkl").text());
        rowData.setPnl(cells.get(5).select(".css-p9rzq1").text());
        rowData.setPnlPercent(cells.get(5).select(".css-11h8yic").text());
        rowData.setRealized(cells.get(5).select(".css-p9rzq1").text());
        rowData.setRealizedPercent(cells.get(6).select(".css-11h8yic").text());
        rowData.setUnrealized(cells.get(7).select(".css-p9rzq1").text());
        rowData.setAverageCost(cells.get(8).select(".css-1rjzkmk").text());
        rowData.setAverageSold(cells.get(8).select(".css-1yd8cmq").text());
        rowData.setBoughtTxnCount(cells.get(9).select(".css-1v7t3hc").text());
        rowData.setSoldTxnCount(cells.get(9).select(".css-23642c").text());
        rowData.setTimeAgo(cells.get(10).text());
        return rowData;
    }
}