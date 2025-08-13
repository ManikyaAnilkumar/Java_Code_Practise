package com.javaprogram.Method;


public class BankBalance

{
	double balance = 890;
	public void deposit(double amount)
	{
		balance = balance + amount;
		System.out.println(amount+"Deposited Successfsfully");
		
	}
	public void checkBalance()
	{
		System.out.println("Your Current Balance is :" +balance);
	}

	public static void main(String[] args) {
		BankBalance account = new BankBalance();
		account.deposit(8955);
		account.checkBalance();
		account.deposit(500);
		account.checkBalance();
		
	}

}
