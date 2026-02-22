package com.osi.executorservice;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
	
	public static void main2(String[] args) {
		ExecutorService executorService = Executors.newSingleThreadExecutor();
		
		Runnable task = () ->  {			
			System.out.println("Task at time " + LocalDateTime.now());
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};
		
		executorService.submit(task);
		executorService.submit(task);
		executorService.shutdown(); 
		try {
			executorService.awaitTermination(10, TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("main method completed");
	}
	
	public static void main(String[] args) {
		ExecutorService executorService = Executors.newFixedThreadPool(2);
		
		Runnable task = () ->  {			
			System.out.println("Task at time " + LocalDateTime.now());
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};
		
		executorService.submit(task);
		executorService.submit(task);
		executorService.submit(task);
		executorService.shutdown(); 
		try {
			executorService.awaitTermination(10, TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("main method completed");
	}
}
