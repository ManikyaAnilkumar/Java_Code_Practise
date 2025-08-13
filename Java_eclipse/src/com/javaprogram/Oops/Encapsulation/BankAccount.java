package com.javaprogram.Oops.Encapsulation;

public class BankAccount {
	
	private double balance;
	

	public BankAccount(double balance) {
		this.balance = balance;
	}


	public double getBalance() {
		return balance;
	}


	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void deposit(double amount)
	{
		if(amount>0)
		{
			balance = balance + amount;
			System.out.println("Deposited :"+amount);	
		}
		else
		{
			System.out.println("Invalid Amount");
		}
	}
  
	public void withdraw(double amount)
	{
		if(amount>0 && amount<= balance)
		{
			balance =balance - amount;
			System.out.println("Withdraw amount :"+amount);
			
		}
		else
		{
			System.out.println("Invalid Amount or funds");
		}
	}
	public static void main(String[] args) {
		BankAccount acc= new BankAccount(1000);
		acc.deposit(200);
		acc.withdraw(500);
		System.out.println("final balance : "+acc.getBalance());
		

		}

	
}

