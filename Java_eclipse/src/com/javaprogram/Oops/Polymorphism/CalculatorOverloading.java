package com.javaprogram.Oops.Polymorphism;

public class CalculatorOverloading {

	public void add(int num1,int num2)
	{
		int result = num1 + num2;
		System.out.println("Result of two Integer number addition is : "+result);
	}
	
	public void add(double num1,double num2)
	{
		double result = num1 + num2;
		System.out.println("Result of two Double number addition is : "+result);
	}
	
	public void add(int num1,int num2,int num3)
	{
		int result = num1 + num2 + num3;
		System.out.println("Result of three Integer number addition is : "+result);
	}
	public static void main(String[] args) {
		CalculatorOverloading sum = new CalculatorOverloading();
		sum.add(1.2, 2.0);
		sum.add(1, 5);
		sum.add(45, 62, 21);

	}

}
