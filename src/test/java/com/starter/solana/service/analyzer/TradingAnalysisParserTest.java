package com.starter.solana.service.analyzer;

import com.starter.solana.service.analyzer.sol.TradingAnalysis;
import com.starter.solana.service.analyzer.sol.TradingAnalysisParser;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TradingAnalysisParserTest {

    @Test
    void parseTradingAnalysis_withValidInput_shouldParseCorrectly() throws IOException {


        String input = "Wallet: 0x123\nTotal Orders: 10\nTotal Trades: 5\nWinning Trades: 3\nLosing Trades: 2\nTotal Volume: $1000.50\nNet Profit: $500.25\nROI: 50%\n";
        TradingAnalysis result = TradingAnalysisParser.parseTradingAnalysis(input);

        assertEquals("0x123", result.getWalletAddress());
        assertEquals(10, result.getTotalOrders());
        assertEquals(5, result.getTotalTrades());
        assertEquals(3, result.getWinningTrades());
        assertEquals(2, result.getLosingTrades());
        assertEquals(1000.50, result.getTotalVolume());
        assertEquals(500.25, result.getNetProfit());
        assertEquals(50.0, result.getRoi());
    }

    @Test
    void parseTradingAnalysis_withEmptyInput_shouldReturnEmptyTradingAnalysis() throws IOException {
        String input = "";
        TradingAnalysis result = TradingAnalysisParser.parseTradingAnalysis(input);

        assertNull(result.getWalletAddress());
        assertEquals(0, result.getTotalOrders());
        assertEquals(0, result.getTotalTrades());
        assertEquals(0, result.getWinningTrades());
        assertEquals(0, result.getLosingTrades());
        assertEquals(0.0, result.getTotalVolume());
        assertEquals(0.0, result.getNetProfit());
        assertEquals(0.0, result.getRoi());
    }

    @Test
    void parseTradingAnalysis_withInvalidNumberFormat_shouldThrowNumberFormatException() {
        String input = "Total Orders: ten\n";

        assertThrows(NumberFormatException.class, () -> {
            TradingAnalysisParser.parseTradingAnalysis(input);
        });
    }

    @Test
    void parseTradingAnalysis_withPercentageValues_shouldParseCorrectly() throws IOException {
        String input = "ROI: 50%\nPercent ROI: 25%\nFixed ROI: 10%\n";
        TradingAnalysis result = TradingAnalysisParser.parseTradingAnalysis(input);

        assertEquals(50.0, result.getRoi());
        assertEquals(25.0, result.getPercentRoi());
        assertEquals(10.0, result.getFixedRoi());
    }

    @Test
    void test() throws IOException {
        String input = "\uD83D\uDCCA Trading Analysis Results\n" +
                "\n" +
                "[Solscan (https://solscan.io/account/4632BMWY69AkVHxN1XLKVuLrednYiLccuMeoXnQBMA7Z)]  [Birdeye (https://birdeye.so/profile/4632BMWY69AkVHxN1XLKVuLrednYiLccuMeoXnQBMA7Z)]  [GMGN (https://gmgn.ai/sol/address/4632BMWY69AkVHxN1XLKVuLrednYiLccuMeoXnQBMA7Z)]\n" +
                "\n" +
                "\uD83D\uDD11 4632BMWY69AkVHxN1XLKVuLrednYiLccuMeoXnQBMA7Z\n" +
                "\n" +
                "\uD83E\uDD34 Overall Statistics:\n" +
                "Total Orders: 450 \uD83D\uDCAB\n" +
                "Total Trades: 157 \uD83E\uDD1D\n" +
                "Winning Trades: 63 \uD83D\uDCC8\n" +
                "Losing Trades: 94 \uD83D\uDCC9\n" +
                "Unpurchased Pairs: 0\n" +
                "Sniped Trades: 0\n" +
                "Over Sold: 0\n" +
                "\n" +
                "\uD83D\uDCB0 Financial Metrics:\n" +
                "Total Volume: 322144.95$ \uD83D\uDCB0\n" +
                "Net Profit: 13469.65$ \uD83D\uDC8E\n" +
                "ROI: 8.73% \uD83D\uDCCA\n" +
                "Percent ROI: 0.06% \uD83E\uDDEE\n" +
                "Fixed ROI: 4.02% \uD83D\uDC51\n" +
                "Average Buy Amount: 626.31$ \uD83E\uDD11\n" +
                "Average Gas Fee: 0.01000 SOL \n" +
                "Average Jito Tip: 0.01000 SOL \uD83D\uDCA1\n" +
                "Average Blox Tip: 0.01000 SOL \uD83E\uDDCA\n" +
                "\n" +
                "\uD83C\uDFC6 Performance Metrics:\n" +
                "Win Rate: 40.13% \n" +
                "Average Based RR: 1.05 \uD83D\uDE80\n" +
                "Average R-Factor RR: 0.04 \uD83D\uDCC8\n" +
                "Median Win: 266.35$ \uD83D\uDD25\n" +
                "Average Loss: 160.25$ \uD83D\uDE22\n" +
                "Longest Winning Streak: 4 \uD83C\uDFC6\n" +
                "Longest Losing Streak: 8 \uD83D\uDC7A\n" +
                "Max Drawdown: 3643.32$ \uD83D\uDCA5\n" +
                "Max Profit: 5693.14$ \uD83D\uDCB5\n" +
                "Avg Purchases Before Sales: 1.22 \uD83D\uDD05\n" +
                "Max Purchases Before Sales: 9 \uD83E\uDE9C (\uD83D\uDCC9)\n" +
                "\n" +
                " Time Characteristics:\n" +
                "Fast Orders: 70 \uD83D\uDD58\n" +
                "Average Orders Per Day: 50.00 \uFE0F\n" +
                "Unique Trading Days: 9 \uFE0F\n" +
                "Average Winning Duration: 3min 38sec \n" +
                "Average Losing Duration: 3min 04sec \n" +
                "\n" +
                "\uD83D\uDC8A Pumpfun Metrics:\n" +
                "Total PF tokens: 84 / 53.50%  \uFE0F\n" +
                "Migrated tokens: 17 / 20.24%  \uD83D\uDCF6\n" +
                "\n" +
                "\uD83E\uDDE2 Liquidity / MCAP purchase spread:\n" +
                "\uD83D\uDC23 < 5K     : 0 / 0 orders\n" +
                "\uD83D\uDC25 5K-20K   : 6 / 38 orders\n" +
                "\uD83D\uDC13 20K-50K  : 98 / 84 orders\n" +
                "\uD83E\uDD85 50K-100K : 24 / 72 orders\n" +
                "\uD83E\uDD81 100K-300K: 2 / 41 orders\n" +
                "\uD83D\uDC09 300K+    : 0 / 10 orders\n" +
                "\uFE0F Median first entry: 31.3k$ / 48.5k$\n" +
                "\n" +
                "Filtered Orders: 3 \uFE0F\n" +
                "\n" +
                "Txs: 950 \uD83D\uDD17";
        TradingAnalysis result = TradingAnalysisParser.parseTradingAnalysis(input);
        System.out.println("wait");
    }

    @Test
    public void parseDurationToMillis(){
        String adw = "Average Winning Duration: 14h 31min 13sec ";
        String adl = "Average Losing Duration: 10h 54min 38sec ";

        String s = TradingAnalysisParser.extractValue(adl);

        long l = TradingAnalysisParser.parseDurationToMillis(s);
        System.out.println(l);
    }
}