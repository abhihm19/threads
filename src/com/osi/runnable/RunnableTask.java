package com.osi.runnable;

/**
 * A simple Runnable implementation that prints the name of the thread it runs
 * on.
 * Demonstrates separating the task from the thread that executes it.
 */
public class RunnableTask implements Runnable {

    @Override
    public void run() {
        System.out.println("RunnableTask running on: " + Thread.currentThread().getName());
    }
}
