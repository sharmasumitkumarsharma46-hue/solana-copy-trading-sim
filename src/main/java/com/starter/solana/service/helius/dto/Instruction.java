package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Instruction {
    private List<String> accounts;
    private String data;
    private String programId;
    private List<InnerInstruction> innerInstructions;
}
