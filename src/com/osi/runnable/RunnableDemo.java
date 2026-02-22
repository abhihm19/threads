package com.osi.runnable;

/**
 * Demonstrates four ways to define and run a Runnable task, progressing from
 * the most verbose to the most concise:
 *
 * 1. Named class implementing Runnable (RunnableTask)
 * 2. Anonymous Runnable inner class
 * 3. Lambda expression (preferred in modern Java)
 * 4. Multiple independent tasks in parallel
 * 5. Shared Runnable instance across threads (GarlandTask — thread-safe via
 * AtomicInteger)
 */
public class RunnableDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Demo 1: Named Runnable class ===");
        demoNamedClass();

        System.out.println("\n=== Demo 2: Anonymous Runnable class ===");
        demoAnonymousClass();

        System.out.println("\n=== Demo 3: Lambda Runnable ===");
        demoLambda();

        System.out.println("\n=== Demo 4: Multiple tasks running in parallel ===");
        demoMultipleTasks();

        System.out.println("\n=== Demo 5: Shared Runnable instance (GarlandTask) ===");
        demoSharedRunnable();
    }

    /** Wraps a named Runnable class in a Thread and starts it. */
    private static void demoNamedClass() throws InterruptedException {
        RunnableTask task = new RunnableTask();
        Thread thread = new Thread(task);
        thread.start();
        thread.join();
        System.out.println("Demo 1 complete.");
    }

    /** Creates a Runnable using an anonymous inner class. */
    private static void demoAnonymousClass() throws InterruptedException {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running from anonymous Runnable on: " + Thread.currentThread().getName());
            }
        };
        Thread thread = new Thread(task);
        thread.start();
        thread.join();
        System.out.println("Demo 2 complete.");
    }

    /** Creates a Runnable using a concise lambda expression. */
    private static void demoLambda() throws InterruptedException {
        Runnable task = () -> System.out.println("Running from lambda on: " + Thread.currentThread().getName());
        Thread thread = new Thread(task);
        thread.start();
        thread.join();
        System.out.println("Demo 3 complete.");
    }

    /** Starts two independent tasks in parallel and waits for both to finish. */
    private static void demoMultipleTasks() throws InterruptedException {
        Runnable task1 = () -> System.out.println("Task 1 running on: " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("Task 2 running on: " + Thread.currentThread().getName());

        Thread thread1 = new Thread(task1, "Worker-1");
        Thread thread2 = new Thread(task2, "Worker-2");
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("Demo 4 complete.");
    }

    /**
     * Shares ONE GarlandTask instance across 5 threads.
     * AtomicInteger ensures the shared flower count is updated safely.
     */
    private static void demoSharedRunnable() throws InterruptedException {
        GarlandTask garlandTask = new GarlandTask();
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(garlandTask, "Garland-Thread-" + (i + 1));
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Demo 5 complete.");
    }
}
