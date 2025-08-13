package com.javaprogram.Oops.Abstraction;
import java.util.Scanner;

abstract class BankAccount {
    int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    abstract void withdraw(int amount);  
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int balance) {
        super(balance);
    }

    void withdraw(int amount) {
        if (amount <= balance && amount <= 5000) {
            balance -= amount;
            System.out.println("Savings Account: Withdrawn " + amount + ", Remaining balance: " + balance);
        } else {
            System.out.println("Savings Account: Cannot withdraw. Limit exceeded or insufficient balance.");
        }
    }
}


class CurrentAccount extends BankAccount {

    CurrentAccount(int balance) {
        super(balance);
    }

    void withdraw(int amount) {
        if (amount <= balance && amount <= 10000) {
            balance -= amount;
            System.out.println("Current Account: Withdrawn " + amount + ", Remaining balance: " + balance);
        } else {
            System.out.println("Current Account: Cannot withdraw. Limit exceeded or insufficient balance.");
        }
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        BankAccount sa = new SavingsAccount(8000);
        System.out.print("Enter amount to withdraw from Savings Account: ");
        int amt1 = sc.nextInt();
        sa.withdraw(amt1);

       
        BankAccount ca = new CurrentAccount(15000);
        System.out.print("Enter amount to withdraw from Current Account: ");
        int amt2 = sc.nextInt();
        ca.withdraw(amt2);
    }
}
