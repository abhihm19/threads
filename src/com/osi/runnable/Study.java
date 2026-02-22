package com.osi.runnable;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Study {

	public static void main2(String[] args) {
		int chapters = 5;
		int durationForEachChapter = 5000;
		
		System.out.println("Started studying physics");

		for (int i = 0; i < chapters; i++) {
			try {
				System.out.println("Started studying chapter: " + (i + 1) + " at " + LocalDateTime.now());
				Thread.sleep(durationForEachChapter);
				System.out.println("Completed studying chapter: " + (i + 1) + " at " + LocalDateTime.now());
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("Completed studying physics");
	}

	public static void main(String[] args) {
		int chapters = 5;
		int durationForEachChapter = 5000;
		List<Thread> threads = new ArrayList<>();

		System.out.println("Started studying");


		for (int i = 0; i < chapters; i++) {
			int chapterNo = i;
			Thread thread = new Thread(() -> {
				try {
					System.out.println("Started studying chapter: " + (chapterNo + 1) + " at " + LocalDateTime.now());
					Thread.sleep(durationForEachChapter);
					System.out.println("Completed studying chapter: " + (chapterNo + 1) + " at " + LocalDateTime.now());
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			});
			thread.start();
			threads.add(thread);
		}

		for (Thread thread : threads) { // ✅ iterate over the list
	        try {
	            thread.join();
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
		System.out.println("Completed Studying");
	}
}
