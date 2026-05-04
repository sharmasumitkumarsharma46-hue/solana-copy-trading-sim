package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SocialLinks {
    @JsonProperty("twitter_username")
    private String twitterUsername;
    private String website;
    private String telegram;
}