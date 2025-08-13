package com.javaprogram.ExceptionHandling;

public class Throw {

	public static void main(String[] args) {
		int age =16;
		if(age<18)
		{
			throw new ArithmeticException(" You are not eligible fot voting");
		}
		else
		{
			System.out.println("You are eligible fot voting");
		}

	}

}
