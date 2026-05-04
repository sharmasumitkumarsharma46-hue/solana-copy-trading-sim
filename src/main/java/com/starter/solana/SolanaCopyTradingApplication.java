package com.starter.solana;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class SolanaCopyTradingApplication {

    public static void main(String[] args) {
        SpringApplication.run(SolanaCopyTradingApplication.class, args);
    }

}
