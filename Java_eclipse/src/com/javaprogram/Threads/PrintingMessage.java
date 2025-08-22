package com.javaprogram.Threads;
//
//class Message1 extends Thread{
//	public void run() {
//		for(int i=0;i<=5;i++)
//		{
//			System.out.println("Message 1 ....Hello");
//		}
//	}
//}
//
//class Message2 extends Thread{
//	public void run() {
//		for(int i=0;i<=5;i++)
//		{
//			System.out.println("Message 2 ....Hello");
//		}
//	}
//}
//
//public class PrintingMessage {
//
//	
//	public static void main(String[] args) {
//		Message1 m1 = new Message1();
//		m1.start();
//		
//		Message2 m2 = new Message2();
//		m2.start();
//
//	}
//
//}


class MessageTask implements Runnable {
    private String message;

    MessageTask(String message) {
        this.message = message;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + message);
        }
    }
}

public class PrintingMessage {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MessageTask("Hello from Message 1"));
        Thread t2 = new Thread(new MessageTask("Hello from Message 2"));

        t1.start();
        t2.start();
    }
}
