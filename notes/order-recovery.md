# The supplier timed out. What happened to the voucher?

[Profile](../README.md) · [Java example](../examples/VoucherRecovery.java) · [中文摘要](#中文摘要)

A shopper uses 30 credits from a balance of 100. The supplier saves the order, but its response is lost. If checkout releases the hold immediately, the shopper can spend the same 30 credits again while the supplier ships the first order.

I used a hold and a follow-up status query for this failure mode in an employee benefits marketplace. The example below isolates the decision that the callback and the query must share.

## Follow one order

| Observation | Available | Held | Spent | Decision |
| --- | ---: | ---: | ---: | --- |
| Before checkout | 100 | 0 | 0 | Accept the order |
| Hold created | 70 | 30 | 0 | Send the supplier request |
| Request times out | 70 | 30 | 0 | Query by the original reference |
| Callback confirms the order | 70 | 0 | 30 | Settle the hold |
| Query confirms the same order | 70 | 0 | 30 | Return the recorded result |

If the supplier definitively rejects the order while the hold is open, release the 30 credits. A missing record immediately after a timeout can reflect a delayed write. Keep the hold open, retry with a limit and escalate unresolved cases for reconciliation.

## When the callback races the query

Both paths should pass the same order reference and verified outcome into one transition. In a database-backed service I would use the following transaction boundary.

1. Match the supplier, reference, amount and currency against the original order.
2. Conditionally change the hold from `HELD` to `CAPTURED` or `RELEASED`. Only the caller that updates one row can move the funds.
3. Update the balance and write the journal entry under a unique settlement reference in the same transaction. Roll back all three changes together if a write fails.
4. If another caller already closed the hold, compare its decision with this one. Repeating the same outcome is harmless. A disagreement needs investigation. A later refund has its own business reference.

## Run it locally

From the repository root, with JDK 21 installed, run

```sh
java examples/VoucherRecovery.java
```

Two concurrent callers observe confirmation. Their order can change, but exactly one captures the hold. The example also shows a rejection and a conflicting report. It uses one in-memory object per order. A Java monitor covers only that object in a single process. The database transaction above is the equivalent boundary across service instances.

## 中文摘要

供应商超时后，订单可能已经创建。先保留冻结的 30 点额度，用原业务单号查单。回调和查单都走同一个结算入口，只有成功修改冻结状态的一方才能动账。重复确认直接返回已有结果，结果冲突则交给对账处理。示例用单个对象演示并发竞争，跨实例处理需要数据库条件更新和事务。
