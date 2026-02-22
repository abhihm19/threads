package com.osi.runnable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

	public static void main2(String[] args) {
		CustomThread customThread = new CustomThread();
		Thread thread = new Thread(customThread);
		thread.start();
		
		try {
			thread.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Main method completed");
	}
	
	public static void main3(String[] args) {
		Runnable task = new Runnable() {
			
			@Override
			public void run() {
				System.out.println("My task from direct Runnable");
			}
		};
		Thread thread = new Thread(task);
		thread.start();
		
		try {
			thread.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Main method completed");
	}
	
	public static void main5(String[] args) {
		Runnable task = () -> System.out.println("My task from direct Runnable using Lambda");
		Thread thread = new Thread(task);
		thread.start();
		
//		try {
//			thread.join();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

		System.out.println("Main method completed");
	}
	
	public static void main6(String[] args) {
		Runnable task1 = () -> System.out.println("doing task 1");
		Runnable task2 = () -> System.out.println("doing task 2");

		Thread thread1 = new Thread(task1);
		thread1.start();
		Thread thread2 = new Thread(task2);
		thread2.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Main method completed");
	}

	public static void main4(String[] args) {
		int noOfThreads = 5;

		for (int i = 0; i < noOfThreads; i++) {
			CustomThread customThread = new CustomThread();
			Thread thread = new Thread(customThread);
			thread.start();
			
			try {
				thread.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		System.out.println("Main method completed");
	}
	
	public static void main(String[] args) {
		Garland garland = new Garland();
		
		for(int i=0; i<5; i++) {
			Thread thread = new Thread(garland);
			thread.start();
		}
	}
}

