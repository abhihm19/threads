package com.osi.thread;

/**
 * Demonstrates creating threads by extending the {@link Thread} class.
 *
 * Key concepts shown:
 * - start() vs run() — start() spawns a new OS thread; run() executes on the
 * current thread
 * - join()           — blocks the calling thread until the target thread finishes
 * - Single vs multi-thread creation
 */
public class ThreadDemo {

    public static void main(String[] args) {
        System.out.println("=== Single Thread Creation ===");
        singleThreadDemo();

        System.out.println("\n=== Multiple Thread Creation ===");
        multiThreadDemo();

        System.out.println("\nMain thread completed.");
    }

    /**
     * Creates and starts ONE thread, then waits for it to finish before continuing.
     * The simplest possible threading example.
     */
    private static void singleThreadDemo() {
        CustomThread thread = new CustomThread("Thread-1");
        thread.start();     // Spawns a new OS thread and calls run() on it
        try {
            thread.join();  // Main thread blocks here until Thread-1 finishes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted: " + e.getMessage());
        }
        System.out.println("Single thread demo complete.");
    }

    /**
     * Creates and starts FIVE threads in a loop.
     * Each thread is joined before the next is started — so they still run sequentially.
     * This demonstrates managing multiple Thread instances, not true parallelism.
     * (See StudyDemo in com.osi.runnable for true parallel execution.)
     */
    private static void multiThreadDemo() {
        int numberOfThreads = 5;

        for (int i = 0; i < numberOfThreads; i++) {
            CustomThread thread = new CustomThread("Thread-" + (i + 1));
            thread.start();
            try {
                thread.join(); // Wait for each thread before starting the next
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Main thread interrupted: " + e.getMessage());
            }
        }
        System.out.println("Multiple thread demo complete.");
    }
}
