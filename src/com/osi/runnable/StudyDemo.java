package com.osi.runnable;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates the performance difference between sequential and parallel
 * execution.
 *
 * Sequential: chapters run one at a time → total time = chapters × duration
 * Parallel: chapters run concurrently → total time ≈ duration of slowest
 * chapter
 */
public class StudyDemo {

    private static final int CHAPTERS = 5;
    private static final int CHAPTER_DURATION_MS = 5000;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Sequential Study ===");
        studySequentially();

        System.out.println("\n=== Parallel Study ===");
        studyInParallel();
    }

    /** Studies all chapters one at a time on the main thread. */
    private static void studySequentially() {
        System.out.println("Started studying (sequential).");
        for (int i = 0; i < CHAPTERS; i++) {
            try {
                System.out.println("Started  chapter " + (i + 1) + " at " + LocalDateTime.now());
                Thread.sleep(CHAPTER_DURATION_MS);
                System.out.println("Finished chapter " + (i + 1) + " at " + LocalDateTime.now());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Interrupted: " + e.getMessage());
            }
        }
        System.out.println("Completed studying (sequential).");
    }

    /**
     * Studies all chapters concurrently using one thread per chapter.
     * Join is called AFTER all threads are started — the key pattern for true
     * parallelism.
     */
    private static void studyInParallel() throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        System.out.println("Started studying (parallel).");

        for (int i = 0; i < CHAPTERS; i++) {
            int chapterNo = i; // Must be effectively final for use in lambda
            Thread thread = new Thread(() -> {
                try {
                    System.out.println("Started  chapter " + (chapterNo + 1) + " at " + LocalDateTime.now());
                    Thread.sleep(CHAPTER_DURATION_MS);
                    System.out.println("Finished chapter " + (chapterNo + 1) + " at " + LocalDateTime.now());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Interrupted: " + e.getMessage());
                }
            });
            thread.start();
            threads.add(thread);
        }

        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Completed studying (parallel).");
    }
}
