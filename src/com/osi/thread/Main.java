package com.osi.thread;

public class Main {

	public static void main2(String[] args) {
		CustomThread customThread = new CustomThread("Thread 1");
		customThread.start();
		try {
			customThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Main Thread");
	}

	public static void main(String[] args) {
		int noOfThreads = 5;
		for (int i = 0; i < noOfThreads; i++) {
			CustomThread customThread = new CustomThread("Thread " + (i+1));
			customThread.start();
			try {
				customThread.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("Main Thread");
	}

}
