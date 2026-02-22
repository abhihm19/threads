package com.osi.reentrantlock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Demonstrates {@link ReentrantLock} as a more flexible alternative to
 * synchronized.
 *
 * Advantages over synchronized:
 * - tryLock() — attempt to acquire without blocking forever
 * - lockInterruptibly() — can be interrupted while waiting for a lock
 * - Fairness option — longest-waiting thread gets the lock first
 * - ReentrantReadWriteLock — allows multiple concurrent readers, exclusive
 * writers
 */
public class ReentrantLockDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Basic Lock / Unlock ===");
        basicLockDemo();

        System.out.println("\n=== tryLock with Timeout ===");
        tryLockDemo();

        System.out.println("\n=== ReadWriteLock ===");
        readWriteLockDemo();
    }

    // ─── Basic lock / unlock ───────────────────────────────────────────────────

    private static int count = 0;
    private static final ReentrantLock lock = new ReentrantLock();

    /**
     * Always unlock in a finally block — guarantees the lock is released
     * even if an exception is thrown inside the critical section.
     */
    private static void basicLockDemo() throws InterruptedException {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    lock.lock();
                    try {
                        count++; // Critical section
                    } finally {
                        lock.unlock(); // Always release in finally!
                    }
                }
            });
            threads[i].start();
        }
        for (Thread t : threads)
            t.join();
        System.out.println("Final count: " + count + "  ← always 10000");
    }

    // ─── tryLock with timeout ──────────────────────────────────────────────────

    private static final ReentrantLock tryLock = new ReentrantLock();

    /**
     * tryLock() returns immediately (or after a timeout) instead of blocking.
     * Useful when you want to do alternative work if the lock is busy.
     */
    private static void tryLockDemo() throws InterruptedException {
        // Hold the lock for 2 seconds from another thread
        Thread holder = new Thread(() -> {
            tryLock.lock();
            try {
                System.out.println("Holder: lock acquired, holding for 2 seconds...");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                tryLock.unlock();
                System.out.println("Holder: lock released.");
            }
        });
        holder.start();
        Thread.sleep(100); // Give the holder time to acquire the lock

        // Try to acquire with a 500ms timeout — will fail since holder has it
        Thread waiter = new Thread(() -> {
            try {
                boolean acquired = tryLock.tryLock(500, TimeUnit.MILLISECONDS);
                if (acquired) {
                    try {
                        System.out.println("Waiter: lock acquired!");
                    } finally {
                        tryLock.unlock();
                    }
                } else {
                    System.out.println("Waiter: could not acquire lock within 500ms — doing alternative work.");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        waiter.start();

        holder.join();
        waiter.join();
        System.out.println("tryLock demo complete.");
    }

    // ─── ReadWriteLock ─────────────────────────────────────────────────────────

    private static final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private static String sharedData = "initial value";

    /**
     * ReadWriteLock allows multiple threads to read concurrently,
     * but writing requires exclusive access (no readers or writers).
     * Ideal for read-heavy, write-rare scenarios (e.g. caches).
     */
    private static void readWriteLockDemo() throws InterruptedException {
        // 3 readers run concurrently
        Thread[] readers = new Thread[3];
        for (int i = 0; i < readers.length; i++) {
            int id = i + 1;
            readers[i] = new Thread(() -> {
                rwLock.readLock().lock();
                try {
                    System.out.println("Reader-" + id + " reads: " + sharedData
                            + " [concurrent with other readers]");
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    rwLock.readLock().unlock();
                }
            });
            readers[i].start();
        }
        for (Thread r : readers)
            r.join();

        // Writer gets exclusive access
        Thread writer = new Thread(() -> {
            rwLock.writeLock().lock();
            try {
                System.out.println("Writer: acquiring exclusive write lock...");
                sharedData = "updated value";
                System.out.println("Writer: data updated to '" + sharedData + "'");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                rwLock.writeLock().unlock();
            }
        });
        writer.start();
        writer.join();
        System.out.println("ReadWriteLock demo complete.");
    }
}
