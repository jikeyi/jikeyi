# Tom 哈迪

**Senior Java Developer** · 8 years of experience · Full-time bachelor’s degree

[中文简历](./resume.zh-CN.md) · [GitHub profile](https://github.com/jikeyi)

## Profile

I have eight years of experience building Java backend services, with a focus on high concurrency, distributed transactions and data consistency. I led the architecture and core development of two platforms from the ground up, one for employee benefits shopping and one for corporate mobility at a bank.

My work spans requirements analysis, domain modeling, reusable components, production troubleshooting and delivery. I use AI tools to help design systems, break work into tasks, generate code, validate changes and review security. I also integrate Web3 services into web applications.

I’m particularly interested in blockchain and Web3. I enjoy learning new technologies, taking ownership of delivery and working through problems under pressure.

## Technical skills

- **Java and distributed systems** — Java concurrency, JVM tuning, design patterns, microservice decomposition and domain modeling. I design and implement distributed transactions, idempotency, rate limits, circuit breakers, graceful degradation and data consistency controls. I also investigate complex production incidents.
- **Frameworks and middleware** — Spring Boot, Spring Cloud, MyBatis, Redis, Kafka, RabbitMQ and Elasticsearch.
- **Databases** — Strong MySQL experience, including SQL optimization and slow query analysis. Familiar with Oracle, TiDB and GaussDB. Basic knowledge of MongoDB.
- **Blockchain** — Knowledge of blockchain fundamentals, EVM-compatible networks, smart contract interaction, wallet integration and on-chain transactions.
- **AI-assisted development** — Codex, Claude Code and Cursor, from requirements analysis through code review.
- **IoT communications** — Netty, custom TCP protocols, real-time WebSocket updates and device integration platforms.
- **Delivery and operations** — Basic knowledge of Docker and Kubernetes (K8s). Familiar with CI/CD, canary and blue-green deployments, code quality gates and distributed tracing.

## Employment

| Employer | Dates | Role |
| --- | --- | --- |
| 深圳长亮科技有限公司 | Aug 2022 – present | Senior Java Developer |
| 成都融达昌腾有限公司 | Jul 2018 – Aug 2022 | Java Developer |

## Projects

### 1. Employee benefits marketplace

**Stack** · Spring Boot, Spring Cloud, Nacos, Sentinel, MySQL, Redis, Kafka, Flink, Spark, Hive, Milvus, Elasticsearch

China Construction Bank built this marketplace for its corporate partners. Employers issue shopping vouchers, and employees use them to shop or redeem benefits. The platform handles supplier onboarding, catalog management, orders, advertising and commission settlement. Personalized recommendations mix organic results with sponsored products to encourage voucher use and increase revenue.

**Scale** · The marketplace serves over 1.5 million users at partner companies and offers more than 100,000 products. Daily orders average over 100,000, with peaks above 300,000.

**Responsibilities**

1. **Orders and voucher settlement** — Designed checkout to reserve voucher funds, place an order with the supplier, then capture or release the hold. Used local transactions, an order state machine, ledger entries and asynchronous recovery to keep balances consistent. When the outcome was unknown, scheduled lookups and reconciliation guarded against duplicate orders, double charges and overspending.
2. **Idempotency and recovery** — Used business reference numbers, unique MySQL indexes, atomic Redis operations and conditional state transitions across APIs, messages, callbacks and balance changes. Implemented order recovery, failed-message retries and reconciliation of supplier orders and ledger entries.
3. **Suppliers and catalog updates** — Combined strategy, factory and adapter patterns to integrate catalog, inventory, pricing, ordering, shipping and after-sales APIs. Centralized authentication, signing and call monitoring with AOP. Accepted updates from the operations console, APIs and message queues. Used Kafka to update Redis, Elasticsearch and Milvus incrementally, with version checks, idempotent consumers and scheduled reconciliation.
4. **Recommendation engine** — Designed candidate retrieval, preliminary ranking, fine ranking and re-ranking. Queried item-based collaborative filtering (ItemCF), Milvus vector search, popular products and employer preferences in parallel, with timeouts and fallbacks. Integrated ranking models, assembled features, diversified categories and blended results.
5. **Ad ranking and billing** — Ranked ads using user profiles, ad popularity, pCTR, pCVR and eCPM. Supported CPM, CPC and CPA billing. Used Redis Lua scripts to enforce budgets, cap impressions and filter duplicate clicks. Made the ratio of organic to sponsored results configurable and filled gaps when candidates were scarce.
6. **User profiles and data processing** — Processed user activity in real time with Kafka and Flink, updated user profiles and served online features through Redis.

[Case study · Recovering a voucher payment after a supplier timeout](./notes/order-recovery.md)

### 2. Telegram market prediction and Web3 wallet system

**Architecture** · Spring Boot, MyBatis, MySQL, Redis, WebSocket, Kafka, TRON, TRC20, HD Wallet

This personal prototype lets users interact with a Telegram bot for cryptocurrency price predictions. It combines live Binance trades and historical mark prices with wallet management, smart contract calls and transaction tracking on the TRON Shasta testnet.

**Responsibilities**

1. **Telegram bot** — Integrated the Telegram Bot API using both webhooks and long polling. Implemented user management, subscriptions, command handling, message deduplication and batch delivery.
2. **Market data** — Built a WebSocket client for Binance aggregate trades with scheduled connection rotation, automatic reconnection and duplicate filtering. Retrieved one-minute mark-price candles through the REST API to evaluate predictions.
3. **HD wallets** — Generated and validated TRON addresses using a hierarchical deterministic wallet. Persisted addresses and refreshed the local cache as wallets were added.
4. **Smart contracts and transfers** — Implemented balance queries and testnet transfers for TRX and TRC20 USDT. Called token contracts, simulated transfers, validated unsigned transaction data, signed transactions and broadcast them.
5. **Transfer tracking** — Scanned confirmed blocks and parsed transactions and contract execution receipts. Extracted the sender, recipient, contract address and amount from `Transfer` events. Matched the addresses against the wallet cache to classify incoming, outgoing and internal transfers.
6. **Persistence and recovery** — Stored blocks, transaction details and the scanner’s progress in MySQL. Used conditional updates and batch writes inside a local transaction to keep the cursor consistent with the data and resume scanning after failures or restarts.

[Case study · Preserving multiple TRC20 transfers when replaying a block](./notes/tron-transfers.md)

### 3. China Construction Bank corporate mobility platform

**Stack** · Spring Boot, Spring Cloud, MyBatis, MySQL, Redis, Elasticsearch, RabbitMQ, WebSocket

The platform serves bank employees and corporate clients. It covers ride-hailing, designated drivers, company vehicles, fuel, charging, parking, maintenance, settlement and invoicing. It connects providers including 滴滴, 曹操, T3, 享道, 首汽 and E 代驾 with internal finance, accounting, HR, office automation and SAP systems to manage trips and control expenses.

**Scale** · Nearly 500,000 employees, about 60,000 orders per working day and peak traffic of approximately 10,000 queries per second. Major sources of traffic included fare estimates, order queries, provider callbacks and GPS history.

**Responsibilities**

1. **Orders** — Developed ride-hailing, designated driver and fuel order features covering order creation, fare estimates, dispatch, driver acceptance, trip management, cancellations, settlement and exception handling.
2. **Provider integrations** — Built a common integration framework using strategy, factory and adapter patterns. Used Spring to route requests to provider-specific implementations and AOP to verify callback signatures centrally.
3. **Order state management** — Handled concurrent, out-of-order, duplicate and missing callbacks through event priorities, distributed locks, event handlers and recovery for missing events. Kept orders moving through valid states and recovered from inconsistent updates.
4. **Accounts and settlement** — Implemented corporate account features, spending limit holds and releases, trip settlement, ledger entries and financial reconciliation.
5. **Real-time services** — Indexed and queried GPS tracks in Elasticsearch, delivered order updates over WebSocket within seconds and used RabbitMQ delayed queues to cancel timed-out orders.
6. **Integration and delivery** — Integrated finance, Amap, invoicing, single sign-on, SAP and object storage services. Used the bank’s internal framework for service governance, gateway traffic controls and end-to-end tracing. Worked on environment configuration, canary releases, blue-green deployments and production troubleshooting.

### 4. Centralized monitoring for special-purpose vehicles

**Stack** · Spring Boot, Netty, WebSocket, Redis, MySQL, MyBatis

This platform gives operators a single view of vehicles and onboard equipment. It combines device communications, telemetry, video, alerts and access control to support live monitoring and on-site troubleshooting.

**Responsibilities**

1. **Architecture and device integration** — Contributed to the system design and built a Netty communication service to exchange data with onboard equipment and parse custom protocols.
2. **Protocol handling** — Separated message reception, parsing, business dispatch and error handling into independent modules.
3. **Real-time data** — Processed device telemetry, persisted business data in MySQL and cached alerts in Redis to reduce query overhead during live monitoring.
4. **Video capture** — Pulled onboard video streams over RTSP, extracted frames and converted them to images for live display.
5. **Live updates and access control** — Pushed device data and video frames over WebSocket and cached user permissions in Redis.
6. **Delivery and stability** — Worked with the client on device integration, communication faults, deployment, runtime monitoring and tuning. Helped resolve on-site connectivity and operational issues.

**Possible extensions** · Use a custom decoder to frame messages split or combined across TCP reads, add connection heartbeats, support per-device subscriptions and rate-limit delivery to slow clients.
