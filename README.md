# Tom 哈迪 · Senior Java Developer

[English résumé](./resume.md) · [中文简历](./resume.zh-CN.md)

I have eight years of Java backend experience. I led the architecture and core development of China Construction Bank’s employee benefits marketplace and corporate mobility platform from the ground up. My work focuses on high-concurrency services, distributed transactions and data consistency.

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
