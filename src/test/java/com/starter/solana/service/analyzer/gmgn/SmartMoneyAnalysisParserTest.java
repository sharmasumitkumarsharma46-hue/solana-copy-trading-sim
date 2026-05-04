package com.starter.solana.service.analyzer.gmgn;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmartMoneyAnalysisParserTest {

    String positiveSmartMoneyReport = "4MtKw51UtCsF2bBjxcNwYoXJifXXTEt88kKZzdBXpLep\n" +
            "\uD83D\uDFE27d Pnl: +2.8%\n" +
            "\uD83D\uDFE27d Realized Profit: +$19.6K\n" +
            "\uD83C\uDFAF7d Winrate: 37.7%\n" +
            "\n" +
            "Last 7d profit:\n" +
            "\uD83D\uDD34\uD83D\uDFE2\uD83D\uDFE2\uD83D\uDFE2\uD83D\uDFE2\uD83D\uDD34\uD83D\uDD34\n" +
            "SOL: -19.08, +94.95, +10.25, +38.45, +139.94, -35.39, -20.65\n" +
            "\n" +
            "\uD83C\uDFC6Unrealized Profits: \uD83D\uDFE2 +$18K+1.2%\n" +
            "\uD83C\uDFC6Total Profit: \uD83D\uDFE2 +$162.7K+11.1%\n" +
            "\uD83D\uDCD77d Buys/Sells: 417/386\n" +
            "\uD83D\uDC81\u200D\uFE0FAvg Buy Sum: 10.132 SOL\n" +
            "\uFE0FSOL Balance: 14.8 SOL\n" +
            "\n" +
            "Unique Tokens: Total 220\n" +
            "\uD83D\uDE80 (5x+)  | 1 | (0.5%)\n" +
            "\uD83D\uDFE9 (2x-5x)  | 3 | (1.4%)\n" +
            "\uD83D\uDFE6 (<2x)  | 82 | (37.3%)\n" +
            "\uD83D\uDFE5 (lost<50%)  | 116 | (52.7%)\n" +
            "\uD83D\uDCA9 (lost>50%)  | 18 | (8.2%) \n" +
            "\n" +
            "Last 5 trades:\n" +
            "\uD83D\uDFE6 SKK (https://gmgn.ai/sol/token/AXva21icgQyqMfGhCH9YTdHRQNRNzZs3jWKgg5EwxyGq)  +26%\n" +
            "\uD83D\uDFE5 ADIOS (https://gmgn.ai/sol/token/GzKSn2xXkpmSwSQMnFiXMKtCBu1TqiFRqGbDHZnGpump)  -37.6%\n" +
            "\uD83D\uDFE5 ELEGYCOIN (https://gmgn.ai/sol/token/ddQn2zKsC6u4Ghxgz3gpAWVgHeeTrmysCMdhU7spump)  -21.3%\n" +
            "\uD83D\uDFE6 FRANKIE (https://gmgn.ai/sol/token/J8Tk8e8bsbifvUSQM8TgVde98NUAVEzE7iedHivZpump)  +13.6%\n" +
            "\uD83D\uDFE6 me (https://gmgn.ai/sol/token/CWiBWhGfbe1en8cBcgSP5wbPDtjMyxUFgftTJ4B3pump)  +11.6%\n" +
            " Click on /rank to view the smart money rank.\n" +
            "\n" +
            "\uD83D\uDD25 NEW: CTO signals, Dex ads, Dex social updates, and more (https://t.me/gmgnsignals/42382)";


    @Test
    void parsePositiveResult() {
        SmartMoneyAnalysis parse = SmartMoneyAnalysisParser.parse(positiveSmartMoneyReport);
        assertEquals("4MtKw51UtCsF2bBjxcNwYoXJifXXTEt88kKZzdBXpLep", parse.getWalletAddress());
        assertEquals(2.8, parse.getPnl7d());
        assertEquals(19600, parse.getRealizedProfit7d());
        assertEquals(37.7, parse.getWinrate7d());
        assertEquals(18000, parse.getUnrealizedProfits());
        assertEquals(162700, parse.getTotalProfit());
        assertEquals(417, parse.getBuys7d());
        assertEquals(386, parse.getSells7d());
        assertEquals(10.132, parse.getAvgBuySum());
        assertEquals(14.8, parse.getSolBalance());
        assertEquals(220, parse.getUniqueTokens());
    }

    String negativeSmartMoneyResult = "" +
            "8UvesDsfvt8J525qAbtndqeyDCCMwoTHDW61RPxT5u5W\n" +
            "\uD83D\uDD347d Pnl: -97.1%\n" +
            "\uD83D\uDD347d Realized Profit: -$17.7\n" +
            "\uD83C\uDFAF7d Winrate: 0%\n" +
            "\n" +
            "Last 7d profit:\n" +
            "\uD83D\uDFE1\uD83D\uDFE1\uD83D\uDFE1\uD83D\uDFE1\uD83D\uDFE1\uD83D\uDFE1\uD83D\uDD34\n" +
            "SOL: 0, 0, 0, 0, 0, 0, -0.1\n" +
            "\n" +
            "\uD83C\uDFC6Unrealized Profits: \uD83D\uDD34 -$28.8-0%\n" +
            "\uD83C\uDFC6Total Profit: \uD83D\uDD34 -$10.5K-6.1%\n" +
            "\uD83D\uDCD77d Buys/Sells: 0/2\n" +
            "\uD83D\uDC81\u200D\uFE0FAvg Buy Sum: 0.058 SOL\n" +
            "\uFE0FSOL Balance: 0 SOL\n" +
            "\n" +
            "Unique Tokens: Total 2\n" +
            "\uD83D\uDE80 (5x+)  | 0 | (0%)\n" +
            "\uD83D\uDFE9 (2x-5x)  | 0 | (0%)\n" +
            "\uD83D\uDFE6 (<2x)  | 0 | (0%)\n" +
            "\uD83D\uDFE5 (lost<50%)  | 0 | (0%)\n" +
            "\uD83D\uDCA9 (lost>50%)  | 2 | (100%) \n" +
            "\n" +
            "Last 5 trades:\n" +
            "\uD83D\uDCA9 fleebr (https://gmgn.ai/sol/token/4FxtVVjQSkwKghNXnGBxx3iSoN3XQcsZ4fmjAbLPpump)  -97.4%\n" +
            "\uD83D\uDCA9 WeAreAllAi (https://gmgn.ai/sol/token/2TcXmVvD288B2EaRczyx8Ho5N6NbFtciUPEr2mQv9URy)  -96.4%\n" +
            " Click on /rank to view the smart money rank.\n" +
            "\n" +
            "\uD83D\uDD25 NEW: Tron Sunpump Meme Live Now! GMGN.AI (https://gmgn.ai/)";

    @Test
    void parseNegativeResult() {
        SmartMoneyAnalysis parse = SmartMoneyAnalysisParser.parse(negativeSmartMoneyResult);
        assertEquals("8UvesDsfvt8J525qAbtndqeyDCCMwoTHDW61RPxT5u5W", parse.getWalletAddress());
        assertEquals(-97.1, parse.getPnl7d());
        assertEquals(-17.7, parse.getRealizedProfit7d());
        assertEquals(0, parse.getWinrate7d());
        assertEquals(-28.8, parse.getUnrealizedProfits());
        assertEquals(-10500, parse.getTotalProfit());
        assertEquals(0, parse.getBuys7d());
        assertEquals(2, parse.getSells7d());
        assertEquals(0.058, parse.getAvgBuySum());
        assertEquals(0, parse.getSolBalance());
        assertEquals(2, parse.getUniqueTokens());
    }

}