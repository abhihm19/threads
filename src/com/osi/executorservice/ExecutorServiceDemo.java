package com.osi.executorservice;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demonstrates using {@link ExecutorService} to manage thread pools.
 *
 * Thread pools reuse a fixed set of threads, avoiding the overhead of creating
 * and destroying a new thread for every task.
 *
 * Key pool types:
 * - newSingleThreadExecutor() → 1 thread; tasks queued and run one at a time
 * - newFixedThreadPool(n) → exactly n threads; extra tasks wait in a queue
 */
public class ExecutorServiceDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Single Thread Executor ===");
        singleThreadDemo();

        System.out.println("\n=== Fixed Thread Pool (size 2) ===");
        fixedThreadPoolDemo();
    }

    /**
     * Submits two tasks to a single-thread executor — runs them one after the
     * other.
     */
    private static void singleThreadDemo() throws InterruptedException {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Runnable task = () -> {
            System.out.println("Task executed at " + LocalDateTime.now()
                    + " on [" + Thread.currentThread().getName() + "]");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Task interrupted: " + e.getMessage());
            }
        };

        executorService.submit(task);
        executorService.submit(task);
        executorService.shutdown();
        executorService.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Single thread executor demo complete.");
    }

    /**
     * Submits three tasks to a pool of 2 — two run concurrently, the third queues.
     */
    private static void fixedThreadPoolDemo() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Runnable task = () -> {
            System.out.println("Task executed at " + LocalDateTime.now()
                    + " on [" + Thread.currentThread().getName() + "]");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Task interrupted: " + e.getMessage());
            }
        };

        executorService.submit(task);
        executorService.submit(task);
        executorService.submit(task); // Queued until a thread is free
        executorService.shutdown();
        executorService.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Fixed thread pool demo complete.");
    }
}
