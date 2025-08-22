package com.javaprogram.Threads;

class ThreadDemo1 extends Thread{
	public void run()
	{
		System.out.println("Hello World");
	}
}
public class DemoThread {

	public static void main(String[] args) {
		ThreadDemo1 t1 = new ThreadDemo1();
		t1.start();

	}

}
