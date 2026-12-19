# Tom · Senior Java Backend Engineer

[English résumé](./resume.md) · [中文简历](./resume.zh-CN.md)

I build Java and Spring Boot services for corporate mobility and e-commerce. In eight years of backend work, I’ve handled the parts of an order that span several systems, from the first price quote to the final reconciliation.

## Selected work

| Domain | Engineering decisions |
| --- | --- |
| **Corporate mobility** | Built provider adapters, centralized callback signature checks and prevented late events from moving a trip backwards. |
| **E-commerce** | Reserved voucher funds at checkout, reconciled timed-out orders and kept search and cache entries in sync. |
| **Personal project · TRON Shasta** | Tracked transfers in confirmed blocks and saved the scanner’s progress for recovery after a restart. I also built a Telegram subscription bot and a BTCUSDT market data client. |

## Read the design or run the code

| Question | Design notes | Java 21 |
| --- | --- | --- |
| The supplier didn’t answer. Is it safe to release the hold? | [Recover an order](./notes/order-recovery.md) | [VoucherRecovery.java](./examples/VoucherRecovery.java) |
| One transaction emitted two transfers. How do we keep both on replay? | [Track TRC20 events](./notes/tron-transfers.md) | [TransferTracker.java](./examples/TransferTracker.java) |

Both examples run offline with a JDK. I wrote them for this portfolio using fictional data.

**Core stack** · Java, Spring Boot, Spring Cloud, MySQL, Redis, Kafka, RabbitMQ and Elasticsearch
