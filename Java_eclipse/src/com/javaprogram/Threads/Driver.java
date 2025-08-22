package com.javaprogram.Threads;
class ThreadDemoUsingRunable implements Runnable{

	@Override
	public void run() {
			System.out.println("ThreadDemoUsingRunable.run() "+Thread.currentThread().getName());
		}
		
	}
public class Driver {

	public static void main(String[] args) {
		System.out.println("Driver.main() START");
		ThreadDemoUsingRunable threadDemoUsingRunable = new ThreadDemoUsingRunable();
		Thread t1 = new Thread(threadDemoUsingRunable);
		t1.start();
		System.out.println("Driver.main() END");
	}

}
