import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/** A single voucher hold. Values are integer credits, scoped to one checkout. */
public final class VoucherRecovery {
    enum State { HELD, CAPTURED, RELEASED }
    enum Outcome { UNKNOWN, CONFIRMED, REJECTED }
    enum Decision { WAIT, APPLIED, DUPLICATE, REVIEW }

    record Balance(long available, long held, long spent) {}

    private final String reference;
    private final long openingBalance;
    private final long amount;
    private State state = State.HELD;

    VoucherRecovery(String reference, long openingBalance, long amount) {
        if (reference == null || reference.isBlank() || amount <= 0 || amount > openingBalance) {
            throw new IllegalArgumentException("Invalid hold");
        }
        this.reference = reference;
        this.openingBalance = openingBalance;
        this.amount = amount;
    }

    // A callback and a status lookup use the same decision under the same lock.
    synchronized Decision reconcile(String order, Outcome outcome) {
        if (!reference.equals(order)) {
            throw new IllegalArgumentException("Unrelated order");
        }
        Objects.requireNonNull(outcome);
        if (outcome == Outcome.UNKNOWN) {
            return state == State.HELD ? Decision.WAIT : Decision.DUPLICATE;
        }
        State target = outcome == Outcome.CONFIRMED ? State.CAPTURED : State.RELEASED;
        if (state == State.HELD) {
            state = target;
            return Decision.APPLIED;
        }
        return state == target ? Decision.DUPLICATE : Decision.REVIEW;
    }

    synchronized Balance balance() {
        return switch (state) {
            case HELD -> new Balance(openingBalance - amount, amount, 0);
            case CAPTURED -> new Balance(openingBalance - amount, 0, amount);
            case RELEASED -> new Balance(openingBalance, 0, 0);
        };
    }

    public static void main(String[] args) throws Exception {
        var hold = new VoucherRecovery("order-1", 100, 30);
        System.out.println("Timeout: " + hold.reconcile("order-1", Outcome.UNKNOWN) + " " + hold.balance());

        var start = new CountDownLatch(1);
        try (var workers = Executors.newFixedThreadPool(2)) {
            Future<Decision> callback = workers.submit(() -> {
                start.await();
                return hold.reconcile("order-1", Outcome.CONFIRMED);
            });
            Future<Decision> lookup = workers.submit(() -> {
                start.await();
                return hold.reconcile("order-1", Outcome.CONFIRMED);
            });
            start.countDown();
            System.out.println("Callback: " + callback.get() + ", lookup: " + lookup.get());
        }
        System.out.println("Late rejection: " + hold.reconcile("order-1", Outcome.REJECTED) + " " + hold.balance());

        var other = new VoucherRecovery("order-2", 100, 30);
        System.out.println("Rejected order: " + other.reconcile("order-2", Outcome.REJECTED) + " " + other.balance());
    }
}
