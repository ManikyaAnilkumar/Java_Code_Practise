package com.javaprogram.Threads;

class StaticMethod {
    public static synchronized void message1() {
        System.out.println(Thread.currentThread().getName() + " -> Hello");
    }

    public static synchronized void message2() {
        System.out.println(Thread.currentThread().getName() + " -> Manikya");
    }
}

class DriverDemo extends Thread {
    DriverDemo(String name) {
        super(name);
    }

    @Override
    public void run() {
    	StaticMethod.message1();
    	StaticMethod.message2();
    }
}

public class StaticMethodDemo {
    public static void main(String[] args) {
    	DriverDemo t1 = new DriverDemo("Thread-1");
    	DriverDemo t2 = new DriverDemo("Thread-2");

        t1.start();
        t2.start();
    }
}
