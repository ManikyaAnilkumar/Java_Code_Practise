package com.javaprogram.Oops.Polymorphism;

class Bank{
	double getInterestRate()
	{
		return 0.0;
	}
}

class SBI extends Bank
{
    @Override
	double getInterestRate()
	{
		return 0.5;
	}
}

class ICICI extends Bank
{
    @Override
	double getInterestRate()
	{
		return 0.7;
	}
}

class HDFC  extends Bank
{
    @Override
	double getInterestRate()
	{
		return 0.9;
	}
}
public class BankOverride {

	public static void main(String[] args) {
		Bank b1 = new Bank();
		System.out.println("Bank Intrest : "+b1.getInterestRate());
		Bank b2 = new HDFC();
		System.out.println("HDFC Bank Intrest : "+b2.getInterestRate());
		Bank b3 = new ICICI();
		System.out.println("ICICI Bank Intrest : "+b3.getInterestRate());
		Bank b4 = new SBI();
		System.out.println("SBI Bank Intrest : "+b4.getInterestRate());
	}

}
