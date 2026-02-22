package com.osi.volatilekw;

/**
 * Demonstrates the volatile keyword and the thread visibility problem.
 *
 * Without volatile, changes made by one thread to a shared variable may not be
 * visible to other threads due to CPU caching and JIT compiler optimizations.
 *
 * volatile guarantees:
 * - Every read comes directly from main memory (no stale cached value)
 * - Every write is immediately flushed to main memory
 * - NOTE: volatile does NOT make compound operations (e.g. count++) atomic
 */
public class VolatileDemo {

    // ─── Without volatile: worker may never see the stop signal ───────────────
    private static boolean stopWithoutVolatile = false;

    // ─── With volatile: stop signal is always visible across threads ──────────
    private static volatile boolean stopWithVolatile = false;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Without volatile (visibility problem) ===");
        demoWithoutVolatile();

        System.out.println("\n=== With volatile (correct visibility) ===");
        demoWithVolatile();
    }

    /**
     * The worker thread may cache stopWithoutVolatile = false locally and loop
     * forever,
     * never seeing the update made by the main thread.
     * (On some JVMs this will hang — add a timeout to observe the difference.)
     */
    private static void demoWithoutVolatile() throws InterruptedException {
        stopWithoutVolatile = false;

        Thread worker = new Thread(() -> {
            int iterations = 0;
            while (!stopWithoutVolatile) { // Worker may read a stale cached value
                iterations++;
                if (iterations > 1_000_000_000) {
                    System.out.println("Worker gave up waiting — stopWithoutVolatile never seen as true!");
                    return;
                }
            }
            System.out.println("Worker stopped (without volatile).");
        });

        worker.start();
        Thread.sleep(100); // Give the worker time to start looping
        stopWithoutVolatile = true;
        worker.join(2000); // Wait up to 2 seconds

        if (worker.isAlive()) {
            System.out.println("Worker is still running — it never saw the update! Interrupting.");
            worker.interrupt();
        }
    }

    /**
     * volatile ensures the worker always reads the latest value of the flag
     * from main memory — it will stop promptly after the main thread sets it.
     */
    private static void demoWithVolatile() throws InterruptedException {
        stopWithVolatile = false;

        Thread worker = new Thread(() -> {
            while (!stopWithVolatile) { // Always reads from main memory
                // Busy-wait
            }
            System.out.println("Worker stopped promptly (with volatile).");
        });

        worker.start();
        Thread.sleep(100);
        stopWithVolatile = true;
        worker.join();
        System.out.println("Volatile demo complete.");
    }
}
