package com.starter.solana.service.dune.dto.query;

import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

@Data
public class Result {
    private List<TraderData> rows;
    private Metadata metadata;
}