package com.javaprogram.Oops.Encapsulation;

class Account{
	private int accountNumber;
	private String name;
	private double balance;
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount)
	{
		if(amount >0) {
			balance = balance + amount;
			System.out.println("Rs "+ amount+ " Credited in Account");	
		}
		else {
			System.out.println("Invalid amount");
		}
		
		
	}
}

public class Bank {

	public static void main(String[] args) {
		Account a = new Account();
		a.setAccountNumber(1256214885);
		a.setBalance(5868);
		a.setName("Manikya");
		a.deposit(5822);
		
		System.out.println("Name of Account Holder :"+a.getName());
		System.out.println("Account Number :"+a.getAccountNumber());
		System.out.println("Balance After Deposit :"+a.getBalance());
		
		
		
	}

}
