// Rules for Method override

package com.javaprogram.Oops.Polymorphism;


class Account{
	
	
	// constructor connot override
//	Account(int i){
//		System.out.println("i");
//	}
	
	
	// final methods cannot be override
	//final Bank doPayment(int balance)
	
	
	public Bank doPayment(int balance) // covarient type means we are using return type as Bank
	{
		System.out.println("Payment done");
		return null;
	}
}

class gPay extends Account{
	@Override
	public SBI doPayment(int balance) // covarient type means we are using return type as Bank child class which is SBI 
	{
		System.out.println("Payment done");
		return null;
	}
}


public class AccountOverride {

	public static void main(String[] args) {
		Account a = new gPay();
		System.out.println(a.doPayment(12));

	}

}