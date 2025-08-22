package com.javaprogram.Threads;

class Numbers extends Thread{
	public void run() {
		for(int i = 0;i<=10;i++)
		{
			System.out.println(i);
		}
	}
}

public class PrintingNumbers {

	public static void main(String[] args) {
		
		Numbers n1 = new Numbers();
		n1.start();
		

	}

}
