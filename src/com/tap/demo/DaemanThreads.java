package com.tap.demo;

class Captian extends Thread{
	@Override
	public void run() {
	try {
		BattingCoach bc = new BattingCoach();
		bc.setName("battingcoach");
		BowlingCoach bowc = new BowlingCoach();
		bowc.setName("bowlingcoach");
		bc.setDaemon(true);
		bowc.setDaemon(true);
		bc.start();
		bowc.start();
		System.out.println("caption entered into the ground");
		Thread.sleep(5000);
		System.out.println("caption Warming up in the ground");
		Thread.sleep(5000);
		System.out.println("caption practicing catches");
		Thread.sleep(5000);
		System.out.println("Caption is running in the ground");
		Thread.sleep(5000);
		System.out.println("Caption is batting in the ground");
		Thread.sleep(5000);
		System.out.println("caption went to hotel");
	}
	catch(Exception e){
		e.printStackTrace();
	}
}
}

class BattingCoach extends Thread{
	@Override
	public void run() {
	
		for(;;) {
			System.out.println("Batting coach in the ground");
			try {
			Thread.sleep(5000);
		}
			catch(Exception e) {
				e.printStackTrace();
			}
			
	}
	
	}
	
}

class BowlingCoach extends Thread{
	@Override
	public void run() {
	
		for(;;) {
			try {
			System.out.println("Bowling coach in the ground");
			Thread.sleep(5000);
		}
			catch(Exception e) {
				e.printStackTrace();
			}
	}
	
	
	}
}
public class DaemanThreads {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Captian c= new Captian();
		c.start();
	}

}
