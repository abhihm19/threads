package com.osi.callable;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
	
	public static void main2(String[] args) {
		Callable<String> task = () -> "returning from callable Task";
		
		ExecutorService executorService = Executors.newSingleThreadExecutor();
		Future<String> future  = executorService.submit(task);
		try {
			String output = future.get();
			System.out.println(output);
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}
		
		System.out.println("Main thread completed");
		
		executorService.shutdown();
	}
	
	public static void main(String[] args) {
		Callable<String> task = () -> "returning from callable Task 1";
		Callable<Integer> task2 = () -> 123;
		
		ExecutorService executorService = Executors.newSingleThreadExecutor();
		Future<String> future  = executorService.submit(task);
		Future<Integer> future2  = executorService.submit(task2);
		try {
			String output = future.get();
			Integer output2 = future2.get();
			System.out.println(output + " " + output2);
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}
		
		System.out.println("Main thread completed");
		
		executorService.shutdown();
	}

}
