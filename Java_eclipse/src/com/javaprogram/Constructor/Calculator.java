package com.javaprogram.Constructor;

public class Calculator {
	
	Calculator(int n1 , int n2)
	{
		int add = n1 + n2;
		System.out.println(" Addtion of "+n1+" + "+n2+" is "+add);
	}
	
	Calculator(double n1,double n2)
	{
		double multiply = n1 * n2;
		System.out.println(" Multiplication of "+n1+" * "+n2+" is "+multiply);
	}
	
	Calculator(String name)
	{
		System.out.println("Length of " +name+" is : " +name.length());
	}

	public static void main(String[] args) {
		new Calculator(10,20);
		new Calculator(0.2,0.5);
		new Calculator("Manikya");

	}

}
