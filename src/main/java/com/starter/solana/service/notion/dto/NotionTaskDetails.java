package com.starter.solana.service.notion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NotionTaskDetails {
    private String id;
    private String dbotxWalletId;
    private List<String> copyWalletIds;
}
