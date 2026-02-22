package com.osi.thread;

/**
 * A simple Thread subclass that prints its name when executed.
 * Demonstrates the most basic way to create a thread in Java — by extending {@link Thread}.
 */
public class CustomThread extends Thread {

    public CustomThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Running: " + getName());
    }
}
