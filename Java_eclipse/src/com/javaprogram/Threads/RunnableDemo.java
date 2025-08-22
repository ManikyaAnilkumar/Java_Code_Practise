package com.javaprogram.Threads;
class Mythreads implements Runnable{

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		
	}
	
}

public class RunnableDemo  {

	public static void main(String[] args) {
		Mythreads thread = new Mythreads();
		Thread t1 = new Thread(thread);
        t1.start();   

        Thread t2 = new Thread(thread);
        t2.start();
	}

}
