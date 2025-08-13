package com.javaprogram.Interface;

@FunctionalInterface
interface Payment
{
	public abstract void Payment(int m);
}

public class Gpay {

	public static void main(String[] args) {
		Payment payment = (m) -> 
			System.out.println("Transaction successful and amount credited Rs. "+m);
		payment.Payment(5000);
	}

}
