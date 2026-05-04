package com.starter.solana.service.dune;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TopTradersQueryParameters {
    @JsonProperty("token_address_0")
    private String tokenAddress0;

    @JsonProperty("token_address_1")
    private String tokenAddress1;

    @JsonProperty("token_address_2")
    private String tokenAddress2;

    @JsonProperty("token_address_3")
    private String tokenAddress3;

    @JsonProperty("token_address_4")
    private String tokenAddress4;

    @JsonProperty("token_address_5")
    private String tokenAddress5;

    @JsonProperty("token_address_6")
    private String tokenAddress6;

    @JsonProperty("token_address_7")
    private String tokenAddress7;

    @JsonProperty("token_address_8")
    private String tokenAddress8;

    @JsonProperty("token_address_9")
    private String tokenAddress9;
}