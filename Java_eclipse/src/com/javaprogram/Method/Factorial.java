package com.javaprogram.Method;

public class Factorial {
	public static int factorial(int n)
	{
		int fact = 1;
		for(int i = 1;i<=n;i++)
		{
			fact = fact*i;
			
		}
		return fact;
		
	}

	public static void main(String[] args) {
		int num=5;
		int number = factorial(num);
		System.out.println("factorial of number is :"+number);
		
	}

}
