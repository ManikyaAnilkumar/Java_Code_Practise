package com.javaprogram.AcessModifier;

 class Bank {
	
	private double balance;
	
	private void updateBalance(double amount) {
		this.balance = balance+amount;
	}

	
	public void deposit(double amount)
	{
		if(amount > 0)
		{
			updateBalance(amount);
			System.out.println("Deposit successful. Current balance : "+balance);
		}
		

	}
	
	public double getBalance()
	{
		return balance;
	}
	

}

public class Private
{
	public static void main(String[] args) {
	Bank account = new Bank();
	account.deposit(1000);
	System.out.println("Balance: "+account.getBalance());
	//account.balance = 5000; // cannot access because of private data only access in same class
	//account.updateBalance(5000);  // cannot access because of private method only access in same class
	}
}

