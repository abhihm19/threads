package com.osi.runnable;

public class Garland implements Runnable {

	int flowers = 100;

	@Override
	public void run() {
		System.out.println("Started making Garland");
		System.out.println("Total flowers count before: " + flowers);

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		flowers -= 20;
		System.out.println("Completed making Garland");
		System.out.println("Total flowers count after: " + flowers);

		
	}

}
