package com.javaprogram.Oops.Inheritance;

class Account {
    double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void showBalance() {
        System.out.println("Account Balance : " + balance);
    }
}


class SavingAccount extends Account {
    double intrestRate;

   
    public SavingAccount(double balance, double intrestRate) {
        super(balance);  
        this.intrestRate = intrestRate;
    }

    public void calculateIntrest() {
        double intrest = (balance * intrestRate) / 100;
        System.out.println("Interest earned : " + intrest);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount(1000, 5);  
        sa.showBalance();                               
        sa.calculateIntrest();                          
    }
}
