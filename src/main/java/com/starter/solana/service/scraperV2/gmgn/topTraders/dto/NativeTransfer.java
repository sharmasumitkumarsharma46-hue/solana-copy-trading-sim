package com.starter.solana.service.scraperV2.gmgn.topTraders.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NativeTransfer {
    private String name;
    
    @JsonProperty("from_address")
    private String fromAddress;
    
    private long timestamp;
}