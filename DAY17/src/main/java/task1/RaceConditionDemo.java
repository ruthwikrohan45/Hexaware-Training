
package task1;

import java.util.concurrent.CountDownLatch;

public class RaceConditionDemo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("RACE CONDITION DEMONSTRATION");

        runTest(1);

        System.out.println("\nSYNCHRONIZED DEMONSTRATION");

        runTest(2);

        System.out.println("\nATOMIC LONG DEMONSTRATION");

        runTest(3);
    }

    public static void runTest(int choice) throws InterruptedException {

        int threadCount = 100;
        long initialBalance = 100000;
        long withdrawAmount = 1000;

        BankAccount account = new BankAccount(initialBalance);

        CountDownLatch ready = new CountDownLatch(threadCount);
        CountDownLatch start = new CountDownLatch(1);

        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {

            threads[i] = new Thread(() -> {

                ready.countDown();

                try {
                    start.await();

                    if (choice == 1) {
                        account.withdrawWithoutSync(withdrawAmount);
                    } else if (choice == 2) {
                        account.withdrawWithSync(withdrawAmount);
                    } else {
                        account.withdrawWithAtomic(withdrawAmount);
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            threads[i].start();
        }

        ready.await();
        start.countDown();

        for (Thread thread : threads) {
            thread.join();
        }

        if (choice == 3) {
            System.out.println("Final Balance: " + account.getAtomicBalance());
        } else {
            System.out.println("Final Balance: " + account.getBalance());
        }

        System.out.println("Expected Balance: 0");
    }
}
