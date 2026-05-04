package com.starter.solana.service.dbot.records.dto;

import lombok.Data;

import java.util.List;

@Data
public class RecordResponse {
    private boolean err;
    private List<DbotxTransaction> res;
    private String docs;
}