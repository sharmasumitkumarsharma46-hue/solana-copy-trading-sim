package com.starter.solana.service.telegram;

import com.starter.solana.service.telegram.config.TelegramAccountConfig;
import it.tdlight.client.*;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class TelegramSimpClientFactory {
    private final SimpleTelegramClientFactory clientFactory;

    public TelegramSimpClientFactory() {
        this.clientFactory = new SimpleTelegramClientFactory();
    }

    public SimpleTelegramClient createSimpleTelegramClient(TelegramAccountConfig config) {
        APIToken apiToken = new APIToken(config.getApiId(), config.getApiHash());
        TDLibSettings settings = TDLibSettings.create(apiToken);

        Path sessionPath = Paths.get("tdlib-session-" + config.getId());
        settings.setDatabaseDirectoryPath(sessionPath.resolve("data"));
        settings.setDownloadedFilesDirectoryPath(sessionPath.resolve("downloads"));

        SimpleTelegramClientBuilder clientBuilder = clientFactory.builder(settings);
        SimpleAuthenticationSupplier<?> authenticationData = AuthenticationSupplier.user(config.getPhoneNumber());

        return clientBuilder.build(authenticationData);
    }

    public void closeFactory() {
        clientFactory.close();
    }
}
