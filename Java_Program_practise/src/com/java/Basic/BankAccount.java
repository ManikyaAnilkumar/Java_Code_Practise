package com.java.Basic;

public class BankAccount {

	private String accountHolder;
	private String accountNumber;
	private double balance;
	
	public BankAccount(String accountHolder,String accountNumber,double balance)
	{
		this.accountHolder= accountHolder;
		this.accountNumber= accountNumber;
		this.balance= balance;
	}
	
	void showAccountDetails()
	{
		System.out.println("Account Details : ");
		System.out.println("Account Holder Name : "+accountHolder);
		System.out.println("Account Number : "+accountNumber);
		System.out.println("Balance : "+balance);
	}
	
	public static void main(String[] args) {
		BankAccount a1 = new BankAccount("Manikya","4589622105550",450000);
		a1.showAccountDetails();
	}

}
