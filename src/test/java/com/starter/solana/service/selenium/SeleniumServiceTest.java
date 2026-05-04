//package com.starter.solana.service.selenium;
//
//import com.starter.solana.service.scraperV2.gmgn.topTraders.TopTradersData;
//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//
//class SeleniumServiceTest {
//
//    SeleniumService service = new SeleniumService();
//
//    @Test
//    void getTrendingCoinsData() throws InterruptedException {
//        service.getTrendingCoinsData();
//    }
//
//    @Test
//    void getTopTradersData() throws IOException, InterruptedException {
//        List<String> addresses = List.of(
//                "6qocE7eQhug7pE7CggAvdNJJMtkHjKaVYRSND7Bwpump",
//                "Drd6JuPM9h6vSbk6jpbVoMbPYiBZonsEsHFSmhigMEgQ",
//                "9Gsw9iw1ZVa3vbaUiGinKWnFT3SV6VW4giKrzXNQpump",
//                "2aVCSF8R74m5Nh18nXUSx1YDNS3Zxj2kQCa3mrdgpump",
//                "2odHeumkiJx46YyNHeZvDjMwsoNhpAgFQuipT96npump",
//                "8AjtHmMJfxf2uKzx8LFgNMQR2ewLwJFF5eeWZfaapump",
//                "9qEJwC56n9YjppaQLjGcuQ39tx86DnkdVS5R9RDtpump",
//                "A1QKpiHPFvK8BCiLcywZGsbnqjN9opZr3qUTwwr5vuxX",
//                "Bb7ZnqoTaLBubW3Pqmyp45FGmQ1iGrBs3AfL5zWQpump",
//                "33MD3pqkgJzD4uvtYqfxZ5V8j7fPpZeToikiXhtkpump"
//        );
//
//        List<TopTradersData> topTradersDatas = new ArrayList<>();
//
//        for (String address : addresses) {
//            List<TopTradersData> topTradersData = service.getTopTradersData(address);
//            topTradersDatas.addAll(topTradersData);
//            Thread.sleep(10000);
//        }
//
//        System.out.println("Liczba pobranych danych: " + topTradersDatas.size());
//        System.out.println("awot");
//    }
//}