package com.osi.synchronize;

/**
 * Demonstrates the synchronized keyword for mutual exclusion between threads.
 *
 * Without synchronization, concurrent access to shared mutable state causes
 * race conditions — unpredictable results that are hard to reproduce.
 *
 * Two approaches are shown:
 * 1. Synchronized method — locks on the instance (this)
 * 2. Synchronized block — locks on an explicit object (finer-grained control)
 */
public class SynchronizedDemo {

    // ─── Shared counter ────────────────────────────────────────────────────────
    private int count = 0;

    /** Increments count — NOT thread-safe without synchronization. */
    private void incrementUnsafe() {
        count++; // Read → Modify → Write: any thread can interleave here
    }

    /** Increments count — thread-safe via synchronized method. */
    private synchronized void incrementSafe() {
        count++;
    }

    // ─── Synchronized block demo ───────────────────────────────────────────────
    private final Object lock = new Object();
    private int blockCount = 0;

    private void incrementWithBlock() {
        synchronized (lock) { // Only one thread at a time enters this block
            blockCount++;
        }
    }

    // ─── Runners ───────────────────────────────────────────────────────────────

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Without Synchronization (Race Condition) ===");
        runUnsafe();

        System.out.println("\n=== With Synchronized Method ===");
        runSafe();

        System.out.println("\n=== With Synchronized Block ===");
        runBlock();
    }

    /**
     * 10 threads each increment the counter 1000 times.
     * Expected total: 10,000 — but race conditions will produce a lower value.
     */
    private static void runUnsafe() throws InterruptedException {
        SynchronizedDemo demo = new SynchronizedDemo();
        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    demo.incrementUnsafe();
                }
            });
            threads[i].start();
        }
        for (Thread t : threads)
            t.join();

        System.out.println("Final count (unsafe): " + demo.count + "  ← expected 10000, likely less");
    }

    /** Same test with synchronized method — always produces exactly 10,000. */
    private static void runSafe() throws InterruptedException {
        SynchronizedDemo demo = new SynchronizedDemo();
        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    demo.incrementSafe();
                }
            });
            threads[i].start();
        }
        for (Thread t : threads)
            t.join();

        System.out.println("Final count (synchronized method): " + demo.count + "  ← always 10000");
    }

    /** Same test using a synchronized block instead of a synchronized method. */
    private static void runBlock() throws InterruptedException {
        SynchronizedDemo demo = new SynchronizedDemo();
        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    demo.incrementWithBlock();
                }
            });
            threads[i].start();
        }
        for (Thread t : threads)
            t.join();

        System.out.println("Final count (synchronized block): " + demo.blockCount + "  ← always 10000");
    }
}
