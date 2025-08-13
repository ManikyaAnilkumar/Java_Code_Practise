package com.javaprogram.Basic;

public class SwapWithTemp {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int temp;
		System.out.println("Before swap A : "+a);
		System.out.println("Before swap B : "+b);
		temp = a;
		a = b;
		b= temp;
		
		System.out.println("After swap A : "+a);
		System.out.println("After swap B : "+b);

	}

}
