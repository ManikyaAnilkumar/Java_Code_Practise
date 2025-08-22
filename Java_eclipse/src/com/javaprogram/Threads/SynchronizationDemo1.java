package com.javaprogram.Threads;

class DemoSynchronization {
    public synchronized void message1() {
        System.out.println(Thread.currentThread().getName() + " -> Hello");
    }

    public synchronized void message2() {
        System.out.println(Thread.currentThread().getName() + " -> Manikya");
    }
}

class Worker extends Thread {
    DemoSynchronization demo; 

    Worker(DemoSynchronization demo, String name) {
        super(name);
        this.demo = demo;
    }

    @Override
    public void run() {
        demo.message1();
        demo.message2();
    }
}

public class SynchronizationDemo1 {
    public static void main(String[] args) {
        DemoSynchronization d = new DemoSynchronization();

        Worker t1 = new Worker(d, "Thread-1");
        Worker t2 = new Worker(d, "Thread-2");

        t1.start();
        t2.start();
    }
}
