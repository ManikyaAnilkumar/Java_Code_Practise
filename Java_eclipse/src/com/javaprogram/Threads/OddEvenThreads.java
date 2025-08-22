package com.javaprogram.Threads;
class OddThread extends Thread {
    public  void run() {
        for (int i = 1; i <= 10; i += 2) 
        {
            System.out.println("Odd Number is : " + i);
        }
    }
}

class EvenThread extends Thread {
    public void run()
    {
        for (int i = 2; i <= 10; i += 2) {
            System.out.println("Even Number is : " + i);
        }
    }
}

public class OddEvenThreads {
    public static void main(String[] args) 
    {
        new OddThread().start();
        new EvenThread().start();
    }
}


