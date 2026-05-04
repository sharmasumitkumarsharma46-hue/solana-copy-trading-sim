package com.starter.solana.service.util;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class UtilController {
    @GetMapping("/convert-wallets")
    public ResponseEntity<List<String>> convertWallets(@RequestBody String rawWallets) {
        List<String> walletList = Arrays.stream(rawWallets.split("\n"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        return ResponseEntity.ok(walletList);
    }
}
