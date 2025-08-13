package com.javaprogram.ExceptionHandling;

public class ThrowAndThrows {
	
	static void checkAge(int age) throws ArithmeticException
	{
		if(age<18)
		{
			throw new ArithmeticException("Age is not valid");
		}
		else
		{
			System.out.println("Age is valid");
		}
	}
	
	public static void main(String[] args) {
		try
		{
			checkAge(16);
		}
		catch(ArithmeticException e)
		{
			e.printStackTrace();
		}
	}

}
