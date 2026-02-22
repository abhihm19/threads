package com.osi.runnable;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * A Runnable task that simulates making a garland by consuming flowers from a
 * shared counter.
 *
 * Uses {@link AtomicInteger} to ensure thread-safe updates when multiple
 * threads share
 * the same GarlandTask instance — fixing the race condition of naive
 * implementations.
 */
public class GarlandTask implements Runnable {

    private final AtomicInteger flowers = new AtomicInteger(100);

    @Override
    public void run() {
        System.out.println(
                "[" + Thread.currentThread().getName() + "] Started making garland. Flowers before: " + flowers.get());
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Thread interrupted: " + e.getMessage());
            return;
        }
        int remaining = flowers.addAndGet(-20); // Atomic decrement — thread-safe
        System.out.println(
                "[" + Thread.currentThread().getName() + "] Completed making garland. Flowers remaining: " + remaining);
    }
}
