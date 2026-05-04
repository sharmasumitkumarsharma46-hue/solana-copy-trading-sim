package com.starter.solana.service.telegram.config;

import com.starter.solana.service.telegram.ClientType;
import com.starter.solana.service.telegram.service.TelegramClientCreator;
import com.starter.solana.service.telegram.service.ThreadSpecificClientPool;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "telegram")
public class TelegramConfig {
    private List<TelegramAccountConfig> accounts;

    @Bean("gmgnPool")
    public ThreadSpecificClientPool gmgnPool(TelegramClientCreator clientCreator) {
        return new ThreadSpecificClientPool(clientCreator, 2, ClientType.GMGN);
    }

    @Bean("solPool")
    public ThreadSpecificClientPool solPool(TelegramClientCreator clientCreator) {
        return new ThreadSpecificClientPool(clientCreator, 1, ClientType.SWA);
    }
}