package com.tap.demo;
class Warriors extends Thread{
	String nuclearBomb1= "Brahmastar";
	String nuclearBomb2= "Sarpastar";
	String nuclearBomb3= "Pashupatastar";
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		if(name.equals("arjuna")) {
			Arjuna();
		}
		else if(name.equals("karna")) {
			Karna();
		}
	}
	synchronized public void Arjuna() {
		try {
			Thread.sleep(5000);
			synchronized (nuclearBomb1){
				System.out.println("Arjuna released Brahmastra");
				Thread.sleep(5000);
				synchronized (nuclearBomb2) {
					System.out.println("Arjuna released Sarpastra");
					Thread.sleep(5000);
					synchronized(nuclearBomb3) {
						System.out.println("Arjuna released Pashupatastra");
					}
				}
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	synchronized public void Karna() {
		try {
			Thread.sleep(5000);
			synchronized (nuclearBomb1){
				System.out.println("Karna released Brahmastra");
				Thread.sleep(5000);
				synchronized (nuclearBomb2) {
					System.out.println("Karna released Sarpastra");
					Thread.sleep(5000);
					synchronized(nuclearBomb3) {
						System.out.println("Karna released Pashupatastra");
					}
				}
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
public class ExampleForSingleRunMethod {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Warriors w = new Warriors();
		Thread t1= new Thread(w);
		t1.setName("arjuna");
		Thread t2= new Thread(w);
		t2.setName("karna");

		t1.start();
		t2.start();
	}

}
