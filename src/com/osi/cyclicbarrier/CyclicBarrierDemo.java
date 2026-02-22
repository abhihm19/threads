package com.osi.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * Demonstrates {@link CyclicBarrier} — a reusable synchronization point where a
 * set of
 * threads must all arrive before any of them can proceed past the barrier.
 *
 * Key difference from CountDownLatch:
 * - CountDownLatch: one or more threads wait for others to FINISH
 * - CyclicBarrier: all threads wait for each other at a MEETING POINT, then all
 * proceed
 * - CyclicBarrier is REUSABLE — after all threads pass, it resets automatically
 *
 * Use cases:
 * - Parallel algorithm phases (e.g. matrix row processing in rounds)
 * - Simulation steps — all entities compute their next state before anyone
 * moves
 */
public class CyclicBarrierDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Single Phase: All threads meet before continuing ===");
        singlePhaseDemo();

        System.out.println("\n=== Multi-Phase Simulation (barrier reuse) ===");
        multiPhaseDemo();
    }

    /**
     * 4 threads each do some work then wait at the barrier.
     * Only after ALL 4 have arrived does any of them continue.
     * The optional barrier action runs once when the last thread arrives.
     */
    private static void singlePhaseDemo() throws InterruptedException {
        int parties = 4;
        CyclicBarrier barrier = new CyclicBarrier(parties,
                () -> System.out.println(">>> All threads reached the barrier — proceeding together!"));

        for (int i = 1; i <= parties; i++) {
            int threadId = i;
            new Thread(() -> {
                try {
                    System.out.println("Thread-" + threadId + " doing initial work...");
                    Thread.sleep((long) (Math.random() * 1000 + 200));
                    System.out.println("Thread-" + threadId + " reached the barrier.");
                    barrier.await(); // Wait for all threads
                    System.out.println("Thread-" + threadId + " passed the barrier.");
                } catch (InterruptedException | BrokenBarrierException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }

        Thread.sleep(4000); // Wait for demo to finish
        System.out.println("Single phase demo complete.");
    }

    /**
     * 3 threads run 3 simulation rounds. The barrier resets after each round
     * so all threads synchronize at the start of every round automatically.
     */
    private static void multiPhaseDemo() throws InterruptedException {
        int parties = 3;
        int rounds = 3;
        CyclicBarrier barrier = new CyclicBarrier(parties);

        for (int i = 1; i <= parties; i++) {
            int threadId = i;
            new Thread(() -> {
                for (int round = 1; round <= rounds; round++) {
                    try {
                        System.out.println("Thread-" + threadId + " computing round " + round + "...");
                        Thread.sleep((long) (Math.random() * 500 + 100));
                        System.out.println("Thread-" + threadId + " waiting at barrier for round " + round);
                        barrier.await(); // Synchronize before next round
                        System.out.println(
                                "Thread-" + threadId + " starting round " + (round + 1 <= rounds ? round + 1 : "done"));
                    } catch (InterruptedException | BrokenBarrierException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }).start();
        }

        Thread.sleep(6000);
        System.out.println("Multi-phase demo complete.");
    }
}
