package com.javaprogram.Oops.Encapsulation;
public class Atm {

    private double balance = 1000;
    private String pin = "1234";

    public void withdraw(double amountToWithdraw, String enterPin) {
        if (enterPin.equals(pin) && amountToWithdraw <= balance) {
            balance = balance - amountToWithdraw;
            System.out.println("balance  post withdraw : " + balance);
        } else {
            System.out.println("Incorrect Pin or Insufficient Balance");
        }
    }

    public void deposit(double amount, String enteredPin) {
        if (enteredPin.equals(pin)) {
            balance = balance + amount;
            System.out.println("Rs " + amount + " deposited new balance: " + balance);
        } else {
            System.out.println("Incorrect Pin");
        }
    }

    public static void main(String[] args) {
        Atm atm = new Atm();
        atm.deposit(120, "1234");
        atm.withdraw(200, "1234");
    }
}

