package com.osi.countdownlatch;

import java.util.concurrent.CountDownLatch;

/**
 * Demonstrates {@link CountDownLatch} — a one-time gate that lets one or more
 * threads wait until a set of operations in other threads completes.
 *
 * Use cases:
 * - Wait for all worker threads to be ready before starting (start-gun pattern)
 * - Wait for all tasks to finish before proceeding (finish-line pattern)
 *
 * Key difference from CyclicBarrier: CountDownLatch is single-use (cannot be
 * reset).
 */
public class CountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Finish-Line Pattern: Wait for all workers to complete ===");
        finishLineDemo();

        System.out.println("\n=== Start-Gun Pattern: All workers start at the same time ===");
        startGunDemo();
    }

    /**
     * Main thread waits until all 5 workers have finished their task.
     * Each worker counts down the latch by 1 when done.
     */
    private static void finishLineDemo() throws InterruptedException {
        int workerCount = 5;
        CountDownLatch latch = new CountDownLatch(workerCount);

        for (int i = 1; i <= workerCount; i++) {
            int workerId = i;
            new Thread(() -> {
                try {
                    System.out.println("Worker-" + workerId + " started.");
                    Thread.sleep((long) (Math.random() * 1000 + 500));
                    System.out.println("Worker-" + workerId + " finished.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown(); // Signal: this worker is done
                }
            }).start();
        }

        System.out.println("Main thread waiting for all workers...");
        latch.await(); // Block until count reaches 0
        System.out.println("All workers done. Main thread proceeding.");
    }

    /**
     * A single latch acts as a start gun — all workers wait at the gate,
     * then proceed simultaneously when the latch is released.
     */
    private static void startGunDemo() throws InterruptedException {
        CountDownLatch startGun = new CountDownLatch(1);

        for (int i = 1; i <= 5; i++) {
            int runnerId = i;
            new Thread(() -> {
                try {
                    System.out.println("Runner-" + runnerId + " is ready and waiting...");
                    startGun.await(); // All runners wait here
                    System.out.println("Runner-" + runnerId + " is running!");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }

        Thread.sleep(500); // Let all runners get to the start line
        System.out.println("Ready... Set...");
        Thread.sleep(500);
        System.out.println("GO!");
        startGun.countDown(); // Release all waiting threads at once
    }
}
