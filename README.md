# Tom 哈迪 · Senior Java Developer

[English résumé](./resume.md) · [中文简历](./resume.zh-CN.md)

I build Java backend services for commerce and payments. Over eight years, I’ve worked on problems ranging from voucher settlement to reconciling out-of-order trip events. I led architecture and core development for an employee benefits marketplace and a corporate mobility platform for a major bank.

![Java 21](https://img.shields.io/badge/Java-21-204763?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-386B31?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005E87?logo=mysql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-A92F28?logo=redis&logoColor=white)
![Kafka](https://img.shields.io/badge/Kafka-23272D?logo=apachekafka&logoColor=white)
![Ethereum](https://img.shields.io/badge/Ethereum-475597?logo=ethereum&logoColor=white)
![TRON](https://img.shields.io/badge/TRON-B51724)

## Featured project · [Crypto Payment Gateway](https://github.com/jikeyi/crypto-payment-gateway)

**When can a store mark an order as paid?** This testnet checkout takes an order from creation through confirmed payment to simulated fulfillment on TRON Shasta and Ethereum Sepolia.

- **Payment monitoring** — Verify the recipient, token contract and amount in TRC20 events. Check receipts for finalized native ETH transfers.
- **Idempotency and recovery** — Commit payment confirmation, scan progress and an outbox event in one MySQL transaction. Resume at the first uncommitted block after an outage.
- **Delivery and caching** — Replay Kafka events without fulfilling an order twice. Cache completed orders in Redis and fall back to MySQL when the cache is unavailable.
- **HD wallet management** — Derive Shasta test addresses, register them in MySQL and refresh the local watch list after commit.

[Try the payment API](https://github.com/jikeyi/crypto-payment-gateway#payment-api) · [Browse the code](https://github.com/jikeyi/crypto-payment-gateway/tree/main/src/main/java/com/jjj/telegramtest/service/payment) · [中文项目说明](https://github.com/jikeyi/crypto-payment-gateway/blob/main/README.zh-CN.md)

## Selected work

| Project | What I built |
| --- | --- |
| **Employee benefits marketplace** | Designed voucher settlement and supplier order recovery for a platform with over 1.5 million users and more than 100,000 orders per day on average. Built recommendation and ad ranking pipelines with real-time user profiles. |
| **Telegram predictions and Web3 wallets** | Built a personal prototype that combines Binance market data, a Telegram bot and HD wallets on the TRON Shasta testnet. Tracked TRX and TRC20 transfers and resumed block scanning after restarts. |
| **Corporate mobility** | Integrated ride providers, handled out-of-order trip events and reconciled corporate expenses. The platform processes about 60,000 orders per working day and handles peaks of roughly 10,000 queries per second. |
| **Special-purpose vehicles** | Built Netty services for onboard devices and streamed telemetry and video frames over WebSocket. |

## Read the design or run the code

| Question | Design notes | Java 21 |
| --- | --- | --- |
| The supplier didn’t answer. Is it safe to release the hold? | [Recover an order](./notes/order-recovery.md) | [VoucherRecovery.java](./examples/VoucherRecovery.java) |
| One transaction emitted two transfers. How do we keep both on replay? | [Track TRC20 events](./notes/tron-transfers.md) | [TransferTracker.java](./examples/TransferTracker.java) |

Both examples run offline with a JDK. I wrote them for this portfolio using fictional data.

**Core stack** · Java, Spring Boot, Spring Cloud, MySQL, Redis, Kafka, RabbitMQ and Elasticsearch
