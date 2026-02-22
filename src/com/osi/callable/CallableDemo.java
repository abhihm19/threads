package com.osi.callable;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Demonstrates using {@link Callable} and {@link Future} to run tasks that
 * return a value.
 *
 * Unlike Runnable (which returns void), Callable<T> can:
 * - Return a typed result
 * - Throw checked exceptions
 *
 * {@link Future#get()} blocks until the background task completes and delivers
 * its result.
 */
public class CallableDemo {

    public static void main(String[] args) {
        System.out.println("=== Single Callable ===");
        singleCallableDemo();

        System.out.println("\n=== Multiple Callables of Different Types ===");
        multipleCallablesDemo();
    }

    /**
     * Submits a single Callable<String> and retrieves its result via Future.get().
     */
    private static void singleCallableDemo() {
        Callable<String> task = () -> "Result from callable task";
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<String> future = executorService.submit(task);
        try {
            String result = future.get(); // Blocks until the task completes
            System.out.println("Received: " + result);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Interrupted while waiting: " + e.getMessage());
        } catch (ExecutionException e) {
            System.err.println("Task threw an exception: " + e.getCause().getMessage());
        } finally {
            executorService.shutdown();
        }
        System.out.println("Single callable demo complete.");
    }

    /**
     * Submits two Callables with different return types and retrieves both results.
     */
    private static void multipleCallablesDemo() {
        Callable<String> task1 = () -> "Result from callable task 1";
        Callable<Integer> task2 = () -> 123;

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<String> future1 = executorService.submit(task1);
        Future<Integer> future2 = executorService.submit(task2);

        try {
            String result1 = future1.get();
            Integer result2 = future2.get();
            System.out.println("Received: " + result1 + " and " + result2);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Interrupted while waiting: " + e.getMessage());
        } catch (ExecutionException e) {
            System.err.println("Task threw an exception: " + e.getCause().getMessage());
        } finally {
            executorService.shutdown();
        }
        System.out.println("Multiple callables demo complete.");
    }
}
