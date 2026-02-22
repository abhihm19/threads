package com.osi.semaphore;

import java.util.concurrent.Semaphore;

/**
 * Demonstrates {@link Semaphore} — a counter that controls how many threads can
 * access a shared resource concurrently.
 *
 * A semaphore with 1 permit acts like a mutex (mutual exclusion lock).
 * A semaphore with N permits allows up to N threads to proceed simultaneously.
 *
 * Use cases:
 * - Database connection pool (limit concurrent DB connections to N)
 * - Rate limiting (allow at most N concurrent API calls)
 * - Parking lot simulation (N spots, threads queue when full)
 */
public class SemaphoreDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Binary Semaphore (acts like a mutex) ===");
        binarySemaphoreDemo();

        System.out.println("\n=== Counting Semaphore (connection pool simulation) ===");
        connectionPoolDemo();
    }

    // ─── Binary semaphore — only 1 thread at a time ───────────────────────────

    private static final Semaphore mutex = new Semaphore(1); // 1 permit = mutex
    private static int sharedCounter = 0;

    /**
     * All 5 threads increment the same counter, but only one can hold the
     * semaphore permit at a time — equivalent to synchronized.
     */
    private static void binarySemaphoreDemo() throws InterruptedException {
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                try {
                    mutex.acquire(); // Wait for a permit
                    try {
                        sharedCounter++;
                        System.out.println(Thread.currentThread().getName()
                                + " incremented counter to: " + sharedCounter);
                        Thread.sleep(200);
                    } finally {
                        mutex.release(); // Always release in finally!
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "BinaryThread-" + (i + 1));
            threads[i].start();
        }
        for (Thread t : threads)
            t.join();
        System.out.println("Final counter: " + sharedCounter + "  ← always 5");
        System.out.println("Binary semaphore demo complete.");
    }

    // ─── Counting semaphore — connection pool simulation ──────────────────────

    private static final int MAX_CONNECTIONS = 3;
    private static final Semaphore connectionPool = new Semaphore(MAX_CONNECTIONS);

    /**
     * 8 threads each want a DB connection, but only 3 can be active at once.
     * The rest queue on the semaphore until a slot is released.
     */
    private static void connectionPoolDemo() throws InterruptedException {
        Thread[] clients = new Thread[8];

        for (int i = 0; i < clients.length; i++) {
            int clientId = i + 1;
            clients[i] = new Thread(() -> {
                try {
                    System.out.println("Client-" + clientId + " waiting for a DB connection... "
                            + "(available: " + connectionPool.availablePermits() + ")");
                    connectionPool.acquire(); // Block until a connection is free
                    try {
                        System.out.println("Client-" + clientId + " acquired connection. "
                                + "Active connections: " + (MAX_CONNECTIONS - connectionPool.availablePermits()));
                        Thread.sleep(1000); // Simulate DB work
                    } finally {
                        connectionPool.release(); // Return connection to pool
                        System.out.println("Client-" + clientId + " released connection.");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            clients[i].start();
        }
        for (Thread t : clients)
            t.join();
        System.out.println("Connection pool demo complete.");
    }
}
