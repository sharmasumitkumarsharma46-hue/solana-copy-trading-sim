package com.starter.solana.service.scraperV2.gmgn.pnl.dto;

import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WalletPnlData implements ScrapedData {
    @JsonProperty("twitter_bind")
    private boolean twitterBind;

    @JsonProperty("twitter_fans_num")
    private int twitterFansNum;

    @JsonProperty("twitter_username")
    private String twitterUsername;

    @JsonProperty("twitter_name")
    private String twitterName;

    private String ens;
    private String avatar;
    private String name;

    @JsonProperty("eth_balance")
    private String ethBalance;

    @JsonProperty("sol_balance")
    private String solBalance;

    @JsonProperty("trx_balance")
    private String trxBalance;

    private String balance;

    @JsonProperty("total_value")
    private double totalValue;

    @JsonProperty("unrealized_profit")
    private double unrealizedProfit;

    @JsonProperty("unrealized_pnl")
    private double unrealizedPnl;

    @JsonProperty("realized_profit")
    private double realizedProfit;

    private double pnl;

    @JsonProperty("pnl_7d")
    private double pnl7d;

    @JsonProperty("pnl_30d")
    private double pnl30d;

    @JsonProperty("realized_profit_7d")
    private double realizedProfit7d;

    @JsonProperty("realized_profit_30d")
    private double realizedProfit30d;

    private double winrate;

    @JsonProperty("all_pnl")
    private double allPnl;

    @JsonProperty("total_profit")
    private double totalProfit;

    @JsonProperty("total_profit_pnl")
    private double totalProfitPnl;

    @JsonProperty("buy_30d")
    private int buy30d;

    @JsonProperty("sell_30d")
    private int sell30d;

    @JsonProperty("buy_7d")
    private int buy7d;

    @JsonProperty("sell_7d")
    private int sell7d;

    private int buy;
    private int sell;

    @JsonProperty("history_bought_cost")
    private double historyBoughtCost;

    @JsonProperty("token_avg_cost")
    private double tokenAvgCost;

    @JsonProperty("token_sold_avg_profit")
    private double tokenSoldAvgProfit;

    @JsonProperty("token_num")
    private int tokenNum;

    @JsonProperty("profit_num")
    private int profitNum;

    @JsonProperty("pnl_lt_minus_dot5_num")
    private int pnlLtMinusDot5Num;

    @JsonProperty("pnl_minus_dot5_0x_num")
    private int pnlMinusDot50xNum;

    @JsonProperty("pnl_lt_2x_num")
    private int pnlLt2xNum;

    @JsonProperty("pnl_2x_5x_num")
    private int pnl2x5xNum;

    @JsonProperty("pnl_gt_5x_num")
    private int pnlGt5xNum;

    @JsonProperty("last_active_timestamp")
    private long lastActiveTimestamp;

    @JsonProperty("followers_count")
    private int followersCount;

    @JsonProperty("is_contract")
    private boolean isContract;

    @JsonProperty("updated_at")
    private long updatedAt;

    @JsonProperty("refresh_requested_at")
    private Long refreshRequestedAt;

    @JsonProperty("avg_holding_peroid")
    private double avgHoldingPeriod;
}