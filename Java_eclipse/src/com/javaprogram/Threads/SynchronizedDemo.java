//a synchronized method locks the object, allowing only one thread to execute
//it at a time while others wait. If the method is static and synchronized, the lock is taken
//on the class instead of the object. Non-synchronized methods do not require any lock, so they 
//can run simultaneously with synchronized methods. This ensures thread safety while still allowing 
//parallel execution when synchronization is not required.

package com.javaprogram.Threads;

class ThreadOddEven {
    public  synchronized void printOdd() {
        for (int i = 1; i <= 10; i += 2) {
            System.out.println("Odd Number is : " + i);
        }
    }

    public synchronized  void printEven() {
        for (int i = 2; i <= 10; i += 2) {
            System.out.println("Even Number is : " + i);
        }
    }
}


class MyOddThread extends Thread {
    ThreadOddEven threadOddEven;

    public MyOddThread(ThreadOddEven threadOddEven) {
        this.threadOddEven = threadOddEven;
    }

    @Override
    public void run() {
        threadOddEven.printOdd();
    }
}


class MyEvenThread extends Thread {
    ThreadOddEven threadOddEven;

    public MyEvenThread(ThreadOddEven threadOddEven) {
        this.threadOddEven = threadOddEven;
    }

    @Override
    public void run() {
        threadOddEven.printEven();
    }
}

public class SynchronizedDemo {
    public static void main(String[] args) {
        ThreadOddEven obj = new ThreadOddEven();

        MyOddThread t1 = new MyOddThread(obj);
        MyEvenThread t2 = new MyEvenThread(obj);

        t1.start();
        t2.start();
    }
}
