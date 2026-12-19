# Tom

**Senior Java Backend Engineer** · 8 years of backend experience · Bachelor’s degree

[中文简历](./resume.zh-CN.md) · [Profile](./README.md)

I build REST APIs and transaction services for corporate travel and online marketplaces. My work spans provider APIs, order state transitions, account limits, settlement and reconciliation. My personal project combines a Telegram bot, a BTCUSDT market data client and a wallet prototype on the TRON Shasta testnet.

## Professional experience

### Senior Java Developer
August 2022 – present

**Corporate mobility platform** · July 2024 – present

- Led backend design and development for a corporate travel platform. Worked on fare estimates, dispatch, trip updates, cancellations and expense settlement.
- Built a common interface for multiple providers. Spring selects the provider adapter, and a Spring AOP aspect verifies callback signatures.
- Used a distributed lock to serialize callbacks for each order and checked event precedence before advancing trip state. Added recovery for missing events and used RabbitMQ to schedule order timeouts.
- Implemented account limit holds and releases, expense records and reconciliation with finance systems. Sent trip updates over WebSocket and indexed GPS data in Elasticsearch.

**Employee benefits marketplace** · August 2022 – July 2024

- Integrated supplier APIs for products, inventory, prices, fulfillment and returns. Used Kafka to propagate catalog changes to Redis, Elasticsearch and Milvus with version checks and idempotent consumers.
- Designed voucher checkout around a balance hold. When a supplier response was lost, a scheduled lookup reconciled the outcome before the hold was settled or released. [Read the recovery case](./notes/order-recovery.md).
- Used business reference numbers, unique MySQL indexes and conditional state updates to handle repeated requests and callbacks.
- Led backend development for recommendations and advertising. Implemented parallel retrieval, fallback on timeout and Redis Lua controls for campaign budgets and impression frequency.

### Java Developer
July 2018 – August 2022

- **Fleet monitoring.** Developed Netty handlers for custom vehicle protocols. Stored telemetry in MySQL, cached alerts in Redis and delivered vehicle status and video frames over WebSocket.
- **Release quality and internal systems.** Consumed test results through Kafka, calculated release metrics and notified owners when thresholds were exceeded. Contributed to HR and finance applications from data modeling through deployment.

## Personal project

### Telegram market data and TRON wallet prototype

- Built a Telegram bot with webhook and long polling support, message deduplication and subscription checks before broadcasts.
- Implemented a Binance aggregate trade WebSocket client and a separate REST query for completed one-minute BTCUSDT mark-price candles.
- Derived HD wallet addresses and implemented TRX and TRC20 test transfers on Shasta. Simulated contract calls and verified the token, recipient and amount before signing locally.
- Returned the locally computed transaction ID on broadcast timeouts so callers could check the chain before retrying.
- Parsed transfer events from confirmed receipts and committed block data and scan progress in a single MySQL transaction. [Read the transfer tracking notes](./notes/tron-transfers.md).

## Technical skills

- **Backend** — Java, Spring Boot, Spring Cloud, MyBatis, Dubbo, REST APIs, Netty and WebSocket
- **Data and messaging** — MySQL, Redis Cluster, Elasticsearch, Kafka, RabbitMQ and Flink
- **Delivery** — CI/CD workflows, staged releases, blue-green deployments and production troubleshooting
