# One transaction, two transfers

[Profile](../README.md) · [Java example](../examples/TransferTracker.java) · [中文摘要](#中文摘要)

In my TRON Shasta wallet prototype, I wanted to answer a practical question. Which transfers involved a wallet I manage, and what happens if the scanner reads the same block twice?

A transaction ID lets the application look up a broadcast. To record a token movement, the scanner waits for a confirmed block, checks the execution result and reads the receipt logs. The token contract can emit more than one transfer in the same transaction.

## A synthetic receipt

The demo watches wallets A and B. All amounts use the token’s smallest unit. The example token has six decimal places. The event positions below count from zero in the original receipt, including unrelated logs.

| Log position | Event | Raw amount | Result |
| ---: | --- | ---: | --- |
| 0 | Approval | — | Ignore |
| 1 | Transfer from another contract | 1,000,000 | Ignore |
| 2 | Outside → A | 3,000,000 | Incoming 3 |
| 3 | Outside → Outside | 1,000,000 | Ignore |
| 4 | Approval | — | Ignore |
| 5 | A → B | 7,000,000 | Internal 7 |

Using only the transaction ID would lose the second transfer. I use the network, transaction ID and **original log position** as the event identity in this example. The internal transfer belongs to two watched wallets but counts as one event. Its net effect across the two wallets is zero.

## Recovery and scope

- In the prototype, I save block data, transaction records and scan progress in one MySQL transaction. If it rolls back, the next pass can revisit the same height. Even a block with no matching wallet should advance the cursor.
- For TRC20 transfers, check the emitting contract and the Transfer event signature before decoding the indexed addresses and amount. Native TRX transfers use a separate parsing path.
- The prototype signs transactions locally. A change I would make before expanding custody is to isolate signing in a dedicated service. The read-only scanner would have no access to keys.

## Run it locally

From the repository root, with JDK 21 installed, run

```sh
java examples/TransferTracker.java
```

The example starts with decoded, fictional receipt logs. It prints two events on the first pass and adds zero on replay. It also skips failed and unconfirmed receipts. It uses an in-memory map and makes no network calls. It does not sign or broadcast transactions.

## 中文摘要

同一笔交易可以包含多条转账日志。先确认交易执行成功，再校验合约和事件，按网络、交易 ID 和过滤前的原始日志序号去重。示例保留第 2 和第 5 号日志，重扫时不重复记录。原型采用本地签名，独立签名服务是后续设计。
