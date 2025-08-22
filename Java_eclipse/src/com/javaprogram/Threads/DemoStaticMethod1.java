package com.javaprogram.Threads;

class StaticMethod1 {
    public static synchronized void printNumbers() {
        System.out.println("MyThread.run() " + Thread.currentThread().getName());
       
    }
}

class MyThreadDemo extends Thread {
    @Override
    public void run() {
        StaticMethod1.printNumbers();
    }
}

public class DemoStaticMethod1 {
    public static void main(String[] args) {
        MyThreadDemo t1 = new MyThreadDemo();
        MyThreadDemo t2 = new MyThreadDemo();

        t1.start();
        t2.start();
    }
}
