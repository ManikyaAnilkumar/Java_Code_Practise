package com.javaprogram.Basic;

public class SwapWithoutTemp {

	public static void main(String[] args) {
		int a =10;
		int b =20;
		System.out.println("Before swap A : "+a);
		System.out.println("Before swap B : "+b);
		
		 a = a+b;
		 b= a- b;
		 a = a-b;
		 System.out.println("After swap A : "+a);
		 System.out.println("After swap B : "+b);
		

	}

}
