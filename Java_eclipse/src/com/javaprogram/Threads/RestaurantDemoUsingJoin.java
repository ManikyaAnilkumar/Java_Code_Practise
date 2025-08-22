package com.javaprogram.Threads;

class Cooking extends Thread{
	public void run() {
		System.out.println("Cooking is done");
	}
}

class Waiter extends Thread{
	public void run() {
		System.out.println("Waiter served cood");
	}
}

public class RestaurantDemoUsingJoin {

	public static void main(String[] args) throws InterruptedException {
		Cooking c = new Cooking();
		c.start();
		c.join();
		Waiter w = new Waiter();
		w.start();

	}

}
