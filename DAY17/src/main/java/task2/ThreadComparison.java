
package task2;

import java.util.concurrent.*;

public class ThreadComparison {

    private static final int TASK_COUNT = 10000;

    public static void main(String[] args) throws InterruptedException {

        System.out.println("PLATFORM THREADS");

        ExecutorService platformExecutor =
                Executors.newFixedThreadPool(100);

        runTasks(platformExecutor);

        System.out.println("\nVIRTUAL THREADS");

        ExecutorService virtualExecutor =
                Executors.newVirtualThreadPerTaskExecutor();

        runTasks(virtualExecutor);
    }

    public static void runTasks(ExecutorService executor)
            throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(TASK_COUNT);

        Runtime runtime = Runtime.getRuntime();

        long memoryBefore =
                runtime.totalMemory() - runtime.freeMemory();

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < TASK_COUNT; i++) {

            executor.execute(() -> {

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();

        long endTime = System.currentTimeMillis();

        long memoryAfter =
                runtime.totalMemory() - runtime.freeMemory();

        executor.shutdown();

        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Total Tasks: " + TASK_COUNT);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ms");

        System.out.println("Memory Before: "
                + (memoryBefore / (1024 * 1024)) + " MB");

        System.out.println("Memory After: "
                + (memoryAfter / (1024 * 1024)) + " MB");
    }
}
