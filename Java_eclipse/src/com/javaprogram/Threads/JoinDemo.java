package com.javaprogram.Threads;
class ThreadOdd extends Thread {
    public void run() {
        for (int i = 0; i < 10; i ++)
        {
        	if(i % 2 !=0){
                System.out.println("Odd Number is : " + i);
            }
        }
        
    }
}

class ThreadEven extends Thread {
	public void run() {
        for (int i = 0; i < 10; i ++)
        {
        	if(i % 2 ==0){
                System.out.println("Even Number is : " + i);
            }
        }
        
    }
}

public class JoinDemo {

	public static void main(String[] args) throws InterruptedException {
		ThreadOdd threadodd = new ThreadOdd();
		threadodd.start();
		threadodd.join();

		ThreadEven threadeven = new ThreadEven();
		threadeven.start();
	}

}
