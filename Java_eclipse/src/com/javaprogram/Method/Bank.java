package com.javaprogram.Method;

public class Bank {

    String bankName = "SBI"; // instance variable

    void showBank() { // instance method
        System.out.println("Bank Name: " + bankName);
    }

    static void welcome() { // static method
        System.out.println("Welcome to the Bank Portal!");
    }

    public static void main(String[] args) {
        // Static method call
        Bank.welcome();

        // Instance method call
        Bank b = new Bank();
        b.showBank();
    }
}
