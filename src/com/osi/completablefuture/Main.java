package com.osi.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Main {

	public static void main2(String[] args) {
		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return "computed result";
		});
		
		System.out.println("Main can do its work");
		
		String result = null;
		try {
			result = future.get();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(result);

	}
	
	public static void main(String[] args) {
		CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return "computed result";
		})
		.thenApply(output -> {
			if(true) throw new RuntimeException("middle failed");
			return "middle " + output;
		})
		.thenApply(output -> {
			return "final " + output;
		})
		.exceptionally(ex -> {
		    return ex.getCause().getMessage();
		})
		.thenAccept(output -> System.out.println("all done: " + output));
		
		System.out.println("Main can do its work");
		
		try {
			future.get();
		} catch (InterruptedException | ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
}
