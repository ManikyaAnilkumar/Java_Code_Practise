package com.javaprogram.Method;

public class Calculator {
	public int add(int a,int b)
	{
		return a + b;
		
	}
	public int sub(int a,int b)
	{
		return a - b;
		
	}
	public int multiply(int a,int b)
	{
		return a * b;
		
	}

	public int div(int a,int b)
	{
		return a / b;
		
	}

	public static void main(String[] args) 
	{
	Calculator n1 = new Calculator();
	System.out.println("Addition of number is :" +n1.add(8, 9));
	System.out.println("Substraction of number is :" +n1.sub(8, 4));
	System.out.println("Multiplication of number is :" +n1.multiply(8, 9));
	System.out.println("Division of number is :" +n1.div(8, 2));
	}

}
