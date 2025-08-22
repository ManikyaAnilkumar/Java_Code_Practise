package com.javaprogram.Threads;

class MyThread extends Thread{
	@Override
	public void run() {
		System.out.println("MyThread.run() "+Thread.currentThread().getName());
		for(int i =  0; i<10;i++)
		{
			System.out.println(" Value of i "+i +" and executed by thread "+ Thread.currentThread().getName());
		}
	}
}

public class MyFirstThread {
	public static void main(String[] args) {
		System.out.println("Inside main()..");
		
		Thread t1 = new Thread(new MyThread());
		t1.setName("MyFirstThread-1");
		t1.start();
		
		Thread t2 = new Thread(new MyThread());
		t2.setName("MyFirstThread-2");
		t2.start();
		
		Thread t3 = new Thread(new MyThread());
		t3.setName("MyFirstThread-3");
		t3.start();
		
		System.out.println("End main()");
		
	}
}
