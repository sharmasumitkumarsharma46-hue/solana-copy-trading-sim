package com.starter.solana.service.analyzer.solSqueezer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolSqueezerAnalysisParserTest {


    String example = "Solscan (https://solscan.io/account/GdzCwHaS6g8gWGqy4YmCLh1BpbwWSxyVbeuuZivKx6ui)  Birdeye (https://birdeye.so/profile/GdzCwHaS6g8gWGqy4YmCLh1BpbwWSxyVbeuuZivKx6ui)  Gmgn (https://gmgn.ai/sol/address/GdzCwHaS6g8gWGqy4YmCLh1BpbwWSxyVbeuuZivKx6ui) \n" +
            "\n" +
            "\uD83D\uDC94\uD83D\uDC9A\uD83D\uDC9A\uD83D\uDC94\uD83D\uDC9A\uD83D\uDC94\uD83D\uDC94\uD83D\uDC9A\uD83E\uDD0D\uD83E\uDD0D\n" +
            "\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\n" +
            "\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\uD83E\uDD0D\n" +
            "\n" +
            "\uD83C\uDFE6 Balance: 21.17 SOL \n" +
            "\uD83D\uDDD3 Trades Period: 6 days \n" +
            " Last Trade: 7 h ago\n" +
            "\uD83D\uDD53 Median Trade Duration: 1 min \uD83D\uDFE1\n" +
            "\uD83D\uDCC8 Avg Trades Per Day: 50.0\n" +
            "\n" +
            "\uD83D\uDED2 Avg Trade Buys/Sells: 1.0 / 1.1\n" +
            "\uD83D\uDED2 Avg Buy Size: 0.996 SOL\n" +
            "\uD83D\uDED2 Median 1st Buy Mcap: 64K\n" +
            "\n" +
            "\uFE0F Avg Gas Fee: 0.00001\n" +
            "\uD83D\uDCA1 Avg Jito Tip: 0.00858\n" +
            "\uD83D\uDCA1 Avg Blox Tip: 0\n" +
            "\n" +
            "\uD83D\uDCCA ROI: 6% \uD83D\uDFE1 Avg Trade ROI: 1% \uD83D\uDFE1\n" +
            "\uD83D\uDCB0 PnL: 18.58 SOL ($3523) \n" +
            "\n" +
            "\uD83C\uDFC6 WinRate: 47%\n" +
            "\uD83C\uDFF9 Longest Win Streak: 8\n" +
            "\uD83D\uDE22 Longest Loss Streak: 9\n" +
            "\uFE0F Win Trades: 142\n" +
            "      \uD83E\uDD37 <x2: 134 \uD83D\uDD25 x2-x5: 7 \uD83D\uDE80 x5+: 1\n" +
            "\uFE0F Loss Trades: 158\n" +
            "-\uFE0F Total Trades: 300\n" +
            "\n" +
            " \uFE0F Sold More Than Bought: 0  \n" +
            " \uFE0F Scam Tokens: 0  \n" +
            " \uFE0F Fast Trades < 1 min: 104 (35%) \uD83D\uDFE1\n" +
            "\n" +
            "\uD83E\uDDE2 MCAP Buys Distribution\n" +
            "\uD83E\uDD5A <5k: 1\n" +
            "\uD83D\uDC23 5k-30k: 47\n" +
            "\uD83D\uDC25 30k-100k: 190\n" +
            "\uD83D\uDC13 100k-300k: 59\n" +
            "\uD83E\uDD85 300k+: 0\n" +
            "\n" +
            "\uD83D\uDD8B\uFE0F Total Tx: 1000+ \uD83D\uDCA5 [Analyse 5k] (https://t.me/solsqueezer_bot?start=analyse5kTx_GdzCwHaS6g8gWGqy4YmCLh1BpbwWSxyVbeuuZivKx6ui)\n" +
            "\uD83D\uDD17 Related Wallets: 1";


    @Test
    void parse() {
        SolSqueezerAnalysis parse = SolSqueezerAnalysisParser.parse(example);
        System.out.println("elo");
    }
}