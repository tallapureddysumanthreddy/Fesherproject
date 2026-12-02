package com.tap.demo;
class Queue{
	private int data;
	boolean checking_Data= false;

	synchronized public void setData(int data) {
		if(checking_Data==false) {
			this.data=data;
			System.out.println("Producer produced the data "+data);
			checking_Data=true;
			notify();
		}
		else {
			try {
				wait();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
		}
	}
	synchronized public void getData() {
		if(checking_Data==true) {
			System.out.println("Consumer consumed the data "+data);
			checking_Data=false;
			notify();
		}
	}

}
class Producer extends Thread{
	Queue a;
	public Producer(Queue q){
		a=q;
	}
	@Override
	public void run() {
		int i=1;

		for( ; ; ) {
				a.setData(i++);
		}
	}
}
class Consumer extends Thread{
	Queue b;
	public Consumer(Queue q) {
		b=q;
	}
	@Override
	public void run() {
		for(;;) {
			b.getData();
		}
	}
}
public class ProducerConsumerProblem {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue q = new Queue();
		Producer p = new Producer(q);
		Consumer c = new Consumer(q);
		p.start();
		c.start();
	}

}
