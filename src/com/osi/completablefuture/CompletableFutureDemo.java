package com.osi.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * Demonstrates {@link CompletableFuture} for composable, non-blocking async
 * programming.
 *
 * Key advantages over plain Future:
 * - Chain operations with thenApply / thenAccept / thenCompose
 * - Handle errors inline with exceptionally()
 * - Main thread stays free while background work runs
 */
public class CompletableFutureDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("=== Basic Async Supply ===");
        basicSupplyDemo();

        System.out.println("\n=== Chained Pipeline with Error Handling ===");
        chainedPipelineDemo();
    }

    /**
     * Runs a supplier asynchronously on a background thread.
     * Main thread stays free — get() blocks only when the value is actually needed.
     */
    private static void basicSupplyDemo() throws InterruptedException, ExecutionException {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Supplier interrupted", e);
            }
            return "computed result";
        });

        System.out.println("Main thread is free to do other work...");
        String result = future.get();
        System.out.println("Future result: " + result);
        System.out.println("Basic supply demo complete.");
    }

    /**
     * Multi-stage async pipeline:
     * supplyAsync → thenApply → thenApply → exceptionally → thenAccept
     *
     * exceptionally() catches any exception from any prior stage
     * and provides a fallback value so the chain can continue.
     */
    private static void chainedPipelineDemo() throws InterruptedException, ExecutionException {
        CompletableFuture<Void> future = CompletableFuture
                .supplyAsync(() -> {
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Supplier interrupted", e);
                    }
                    return "computed result";
                })
                .thenApply(output -> {
                    // Intentionally throws to demonstrate exceptionally() error recovery
                    throw new RuntimeException("Pipeline stage failed intentionally");
                })
                .thenApply(output -> "final: " + output)
                .exceptionally(ex -> "Recovered from: " + ex.getCause().getMessage())
                .thenAccept(output -> System.out.println("Pipeline done: " + output));

        System.out.println("Main thread is free to do other work...");
        future.get();
        System.out.println("Chained pipeline demo complete.");
    }
}
