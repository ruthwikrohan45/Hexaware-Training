
package task1;

import java.util.concurrent.atomic.AtomicLong;

public class BankAccount {

    private long balance;
    private AtomicLong atomicBalance;

    public BankAccount(long balance) {
        this.balance = balance;
        this.atomicBalance = new AtomicLong(balance);
    }

    public void withdrawWithoutSync(long amount) {
        if (balance >= amount) {
            long currentBalance = balance;

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            balance = currentBalance - amount;
        }
    }

    public synchronized void withdrawWithSync(long amount) {
        if (balance >= amount) {
            long currentBalance = balance;

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            balance = currentBalance - amount;
        }
    }

    public void withdrawWithAtomic(long amount) {
        atomicBalance.addAndGet(-amount);
    }

    public long getBalance() {
        return balance;
    }

    public long getAtomicBalance() {
        return atomicBalance.get();
    }
}
