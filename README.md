# Solana Copy-Trading Simulator

[![Build](https://github.com/mpusio/solana-copy-trading-sim/actions/workflows/build.yml/badge.svg)](https://github.com/mpusio/solana-copy-trading-sim/actions/workflows/build.yml)
[![Java](https://img.shields.io/badge/Java-21-blue.svg)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Research and back-testing platform for Solana wallet copy-trading strategies. Pulls swap activity from Solscan / Helius / GMGN, groups it by token, runs configurable take-profit / stop-loss / multi-level exit strategies against historical OHLCV data, and reports portfolio P&L, win rate, drawdown and other metrics.

## Highlights

- **Multi-source data ingestion**: Solscan (DeFi swap activity), Helius (transaction enrichment), GMGN (Solana token feeds + OHLCV), Dune Analytics (top-trader queries), GeckoTerminal, custom scrapers built on Selenium + jsoup + ZenRows.
- **Strategy back-testing**: groups buys per token, simulates sells using strategies plugged into a `SimulatorStrategies` registry (single take-profit, multi-level take-profit, stop-loss). Computes fixed and percent ROI, max drawdown, win rate, average winning/losing trade duration, and more.
- **Telegram research bots**: `tdlight` integration scrapes signal channels (sol, gmgn, solsqueezer) and forwards events through RabbitMQ to scraper / portfolio analysis pipelines.
- **Notion sync**: pushes wallet stats / tasks / copy lists to Notion databases for human review.
- **MongoDB persistence** with caching (Caffeine) for OHLCV lookups and wallet processing tracker (avoid re-processing recently scanned wallets).
- **Modular service layout**: clear separation between scrapers, analyzers, simulators, portfolio math, and external integrations.

## Tech stack

| Layer            | Tech                                                                 |
| ---------------- | -------------------------------------------------------------------- |
| Language / build | Java 21, Gradle 8                                                    |
| Framework        | Spring Boot 3.3 (Web, Data MongoDB, AMQP, Cache, Retry, Aspects)     |
| Persistence      | MongoDB                                                              |
| Messaging        | RabbitMQ                                                             |
| Scraping         | Selenium 4.26, jsoup 1.18, OkHttp, Apache HttpClient 5               |
| Telegram         | tdlight-java 3.4 (multi-account orchestration)                       |
| External APIs    | Solscan, Helius, GMGN, Dune Analytics, Notion, GeckoTerminal         |
| Files            | Apache POI (Excel reports)                                           |
| Tests            | JUnit 5                                                              |

## Architecture

```
service/
  scraper/        scraper implementations per source (gmgn, geckoterminal, solscan, ...)
  scraperV2/      newer scraping pipeline with caching + retry + RabbitMQ work queues
  solscan/        wallet DeFi activity client + DTO mapping
  helius/         transaction enrichment + fee analysis
  analyzer/       parsers turning text-based broker reports into typed analyses
  simulator/      strategy registry + back-testing engine
  portfolio/      P&L aggregation, ROI calculators, swap grouping
  stats/          report writers (Excel, Notion)
  cache/          OHLCV cache abstraction
  rabbitmq/       publishers and consumers for cross-pipeline messaging
  telegram/       TDLight client config + signal handlers
  comparison/     multi-strategy comparison entry points
  trading/        order execution paths
  app/            top-level orchestration services
```

## Running locally

### Prerequisites

- Java 21
- Docker (for MongoDB and RabbitMQ)
- Telegram API id / hash from <https://my.telegram.org/apps>
- API keys for the data providers you want to enable (Solscan, Helius, Dune, Notion, etc.)

### 1. Configure secrets

Copy the example configuration files and fill in real values:

```bash
cp src/main/resources/application-example.properties src/main/resources/application.properties
cp src/main/resources/application-example.yml         src/main/resources/application.yml
```

### 2. Start supporting services

```bash
docker run -d --name copy-trading-mongo -p 27017:27017 mongo:latest
docker run -d --name copy-trading-rabbit -p 5672:5672 -p 15672:15672 rabbitmq:management
```

### 3. Run

```bash
./gradlew bootRun
```

## Tests

```bash
./gradlew test
```

Many of the existing tests hit external APIs directly and are effectively integration tests; CI only runs `./gradlew assemble` to verify compilation. Pure unit tests (URL builders, ROI calculators, util helpers) can be run locally without secrets.

## License

MIT
