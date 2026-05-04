package com.starter.solana.service.scraper.geckoterminal;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class GeckoTerminalFetcher {

    private GeckoTerminalFetcher() {
    }

    public static List<GeckoTerminalData> fetchTokenData(String html) {
        List<GeckoTerminalData> dataList = new ArrayList<>();
        
        Document document = Jsoup.parse(html);
        Elements tbody = document.select("tbody");
        Elements rows = tbody.select("tr.group");
        
        for (Element row : rows) {
            GeckoTerminalData tokenData = GeckoTerminalDataParser.parseRow(row);
            dataList.add(tokenData);
        }
        
        log.info("Fetched {} tokens", dataList.size());
        return dataList;
    }

}