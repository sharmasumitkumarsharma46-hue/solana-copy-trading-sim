package com.starter.solana.service.dbot.records.dto;

import lombok.Data;

@Data
public class Tax {
    private double rate;
    private String amount;
    private TokenDetails info;
}