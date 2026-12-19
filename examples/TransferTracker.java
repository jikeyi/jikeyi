import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Offline, single-writer scanner for fictional, already decoded receipts. */
public final class TransferTracker {
    enum Direction { INCOMING, OUTGOING, INTERNAL }
    sealed interface Log permits Transfer, Other {}
    record Other(String name) implements Log {}
    record Transfer(String contract, String from, String to, BigInteger units) implements Log {}
    record Receipt(String network, String txId, boolean confirmed, boolean success, List<Log> logs) {
        Receipt {
            logs = List.copyOf(logs);
        }
    }
    record EventId(String network, String txId, int logIndex) {}
    record Movement(Transfer transfer, Direction direction) {}

    private final String network;
    private final String token;
    private final Set<String> wallets;
    private final Map<EventId, Movement> events = new LinkedHashMap<>();

    TransferTracker(String network, String token, Set<String> wallets) {
        this.network = network;
        this.token = token;
        this.wallets = Set.copyOf(wallets);
    }

    int accept(Receipt receipt) {
        if (!network.equals(receipt.network()) || !receipt.confirmed() || !receipt.success()) {
            return 0;
        }
        int added = 0;
        for (int i = 0; i < receipt.logs().size(); i++) {
            if (!(receipt.logs().get(i) instanceof Transfer t) || !token.equals(t.contract())) {
                continue;
            }
            boolean sender = wallets.contains(t.from());
            boolean receiver = wallets.contains(t.to());
            if (!sender && !receiver) {
                continue;
            }
            Direction direction = sender && receiver ? Direction.INTERNAL
                    : sender ? Direction.OUTGOING : Direction.INCOMING;
            // Use the index in the complete receipt, before wallet or token filtering.
            var id = new EventId(receipt.network(), receipt.txId(), i);
            var movement = new Movement(t, direction);
            Movement prior = events.putIfAbsent(id, movement);
            if (prior == null) {
                added++;
            } else if (!prior.equals(movement)) {
                throw new IllegalStateException("Conflicting receipt at " + id);
            }
        }
        return added;
    }

    public static void main(String[] args) {
        var tracker = new TransferTracker("shasta", "demo-token", Set.of("A", "B"));
        List<Log> logs = List.of(
                new Other("Approval"),
                new Transfer("other-token", "X", "A", BigInteger.valueOf(1_000_000)),
                new Transfer("demo-token", "X", "A", BigInteger.valueOf(3_000_000)),
                new Transfer("demo-token", "X", "Y", BigInteger.valueOf(1_000_000)),
                new Other("Approval"),
                new Transfer("demo-token", "A", "B", BigInteger.valueOf(7_000_000))
        );
        var receipt = new Receipt("shasta", "tx-1", true, true, logs);
        System.out.println("Pending: " + tracker.accept(new Receipt("shasta", "tx-1", false, true, logs)));
        System.out.println("Failed: " + tracker.accept(new Receipt("shasta", "tx-2", true, false, logs)));
        System.out.println("First pass: " + tracker.accept(receipt));
        tracker.events.forEach((id, event) -> {
            Transfer t = event.transfer();
            var amount = new BigDecimal(t.units(), 6);
            System.out.printf("%s[%d] %s %s -> %s %s%n", id.txId(), id.logIndex(),
                    event.direction(), t.from(), t.to(), amount.toPlainString());
        });
        System.out.println("Replay: " + tracker.accept(receipt));
    }
}
