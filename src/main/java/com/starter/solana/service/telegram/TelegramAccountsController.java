package com.starter.solana.service.telegram;

import com.starter.solana.service.analyzer.solSqueezer.CombinedFilterCriteria;
import com.starter.solana.service.telegram.service.TelegramClientCreator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

@Slf4j
@RestController
@RequestMapping("/telegram")
public class TelegramAccountsController {
    private static final int DEFAULT_SWA_START = 0;
    private static final int DEFAULT_SWA_END = 1;
    private static final int DEFAULT_GMGN_START = 5;
    private static final int DEFAULT_GMGN_END = 15;
    private static final int DEFAULT_SOLSQUEEZER_START = 15;
    private static final int DEFAULT_SOLSQUEEZER_END = 16;
    private static final long DEFAULT_DELAY = TimeUnit.SECONDS.toMillis(15);

    private final TelegramClientCreator telegramClientCreator;

    public TelegramAccountsController(TelegramClientCreator telegramClientCreator) {
        this.telegramClientCreator = telegramClientCreator;
    }

    @GetMapping("/init-swa-clients")
    public ResponseEntity<String> initSwaTelegramClients(
            @RequestParam(required = false) Integer start,
            @RequestParam(required = false) Integer end) {
        try {
            int startIndex = start != null ? start : DEFAULT_SWA_START;
            int endIndex = end != null ? end : DEFAULT_SWA_END;
            
            validateRange(startIndex, endIndex);
            
            IntStream.range(startIndex, endIndex)
                    .forEach(telegramClientCreator::initializeSolClient);
            
            return ResponseEntity.ok("Successfully initialized SWA clients in range " + startIndex + " to " + endIndex);
        } catch (Exception e) {
            return handleException("Error initializing SWA clients", e);
        }
    }

    @GetMapping("/init-gmgn-clients")
    public ResponseEntity<String> initGmgnTelegramClients(
            @RequestParam(required = false) Integer start,
            @RequestParam(required = false) Integer end) {
        try {
            int startIndex = start != null ? start : DEFAULT_GMGN_START;
            int endIndex = end != null ? end : DEFAULT_GMGN_END;
            
            validateRange(startIndex, endIndex);
            
            IntStream.range(startIndex, endIndex)
                    .forEach(telegramClientCreator::initializeGmgnClient);
            
            return ResponseEntity.ok("Successfully initialized GMGN clients in range " + startIndex + " to " + endIndex);
        } catch (Exception e) {
            return handleException("Error initializing GMGN clients", e);
        }
    }

    @GetMapping("/init-solsqueezer-autoscan-clients")
    public ResponseEntity<String> initSolSqueezerAutoscanTelegramClients(
            @RequestBody CombinedFilterCriteria combinedFilterCriteria,
            @RequestParam(required = false) Integer start,
            @RequestParam(required = false) Integer end) {
        try {
            int startIndex = start != null ? start : DEFAULT_SOLSQUEEZER_START;
            int endIndex = end != null ? end : DEFAULT_SOLSQUEEZER_END;
            
            validateRange(startIndex, endIndex);
            
            IntStream.range(startIndex, endIndex)
                    .forEach(e -> telegramClientCreator.initializeSolSqueezerAutoscanClient(e, combinedFilterCriteria));
            
            return ResponseEntity.ok("Successfully initialized SolSqueezer Autoscan clients in range " + startIndex + " to " + endIndex);
        } catch (Exception e) {
            return handleException("Error initializing SolSqueezer Autoscan clients", e);
        }
    }

    @PostMapping("/authorize-swa-bots")
    public ResponseEntity<String> authorizeSwaBots(
            @RequestParam String text,
            @RequestParam(required = false) Integer start,
            @RequestParam(required = false) Integer end,
            @RequestParam(required = false) Long delayMs) {
        try {
            int startIndex = start != null ? start : DEFAULT_SWA_START;
            int endIndex = end != null ? end : DEFAULT_SWA_END;
            long delay = delayMs != null ? delayMs : DEFAULT_DELAY;
            
            validateRange(startIndex, endIndex);
            
            return authorize(startIndex, endIndex, delay, (id) -> {
                telegramClientCreator.initializeSolClient(id);
                TelegramClient client = telegramClientCreator.getSolClient(id);
                client.sendSimpleMessage(text);
                log.info("SOL #{} authorized", id);
                return "Message sent";
            });
        } catch (Exception e) {
            return handleException("Error authorizing SWA bots", e);
        }
    }

    @PostMapping("/authorize-gmgn-bots")
    public ResponseEntity<String> authorizeGmgnBots(
            @RequestParam String text,
            @RequestParam(required = false) Integer start,
            @RequestParam(required = false) Integer end,
            @RequestParam(required = false) Long delayMs) {
        try {
            int startIndex = start != null ? start : DEFAULT_GMGN_START;
            int endIndex = end != null ? end : DEFAULT_GMGN_END;
            long delay = delayMs != null ? delayMs : DEFAULT_DELAY;
            
            validateRange(startIndex, endIndex);
            
            return authorize(startIndex, endIndex, delay, (id) -> {
                telegramClientCreator.initializeGmgnClient(id);
                TelegramClient client = telegramClientCreator.getGmgnClient(id);
                client.sendSimpleMessage(text);
                log.info("GMGN #{} authorized", id);
                return "Message sent";
            });
        } catch (Exception e) {
            return handleException("Error authorizing GMGN bots", e);
        }
    }

    @PostMapping("/authorize-solsqueezer-autoscan-bots")
    public ResponseEntity<String> authorizeSolSqueezerAutoscanBots(
            @RequestParam String text,
            @RequestParam(required = false) Integer start,
            @RequestParam(required = false) Integer end,
            @RequestParam(required = false) Long delayMs) {
        try {
            int startIndex = start != null ? start : DEFAULT_SOLSQUEEZER_START;
            int endIndex = end != null ? end : DEFAULT_SOLSQUEEZER_END;
            long delay = delayMs != null ? delayMs : DEFAULT_DELAY;
            
            validateRange(startIndex, endIndex);
            
            return authorize(startIndex, endIndex, delay, (id) -> {
                telegramClientCreator.initializeSolSqueezerAutoscanClient(id, new CombinedFilterCriteria());
                TelegramClient client = telegramClientCreator.getSolSqueezerAutoscanClient(id);
                client.sendSimpleMessage(text);
                log.info("SolSqueezer Autoscan #{} authorized", id);
                return "Message sent";
            });
        } catch (Exception e) {
            return handleException("Error authorizing SolSqueezer Autoscan bots", e);
        }
    }

    private void validateRange(int start, int end) {
        if (start < 0) {
            throw new IllegalArgumentException("Start index cannot be negative");
        }
        if (end <= start) {
            throw new IllegalArgumentException("End index must be greater than start index");
        }
        if ((end - start) > 50) {
            throw new IllegalArgumentException("Range too large. Maximum allowed range is 50");
        }
    }

    private ResponseEntity<String> handleException(String message, Exception e) {
        log.error(message, e);
        return ResponseEntity.internalServerError()
                .body(message + ": " + e.getMessage());
    }

    private ResponseEntity<String> authorize(int start, int end, long delay, AuthorizeOperation operation) {
        StringBuilder results = new StringBuilder();
        
        for (int i = start; i < end; i++) {
            try {
                String result = operation.execute(i);
                results.append(String.format("Bot #%d: %s%n", i, result));
                if (i < end - 1) {
                    Thread.sleep(delay);
                }
            } catch (Exception e) {
                log.error("Error processing bot #{}", i, e);
                results.append(String.format("Bot #%d: Error - %s%n", i, e.getMessage()));
            }
        }
        
        return ResponseEntity.ok(results.toString());
    }

    @FunctionalInterface
    private interface AuthorizeOperation {
        String execute(int id) throws Exception;
    }
}