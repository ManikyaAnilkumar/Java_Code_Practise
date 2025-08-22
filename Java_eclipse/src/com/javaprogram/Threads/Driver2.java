package com.javaprogram.Threads;

class ThreadDemo extends Thread{

	@Override
	public void run() {
		//RUNNING
			System.out.println("ThreadDemo.run() "+Thread.currentThread().getName());
			try {
				Thread.sleep(2000); // BLOCKED / WAIT --> RUNNABLE
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			//RUNNING
			System.out.println("ThreadDemo.run() END");
		}
		
	}
public class Driver2 {

	public static void main(String[] args) {
		System.out.println("start main()");
		Thread t1 = new Thread(new ThreadDemo());//NEW
		t1.run(); //RUNNABLE
		//TERMINATE
		System.out.println("Driver2.main() END");
		
		//once thread ends we can't restart thread  -->  illegalthreadexception error we ll get
	}

}
