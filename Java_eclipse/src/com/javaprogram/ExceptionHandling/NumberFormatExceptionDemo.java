package com.javaprogram.ExceptionHandling;

public class NumberFormatExceptionDemo {

	public static void main(String[] args) {
		try {
			String s ="abc";
			int num = Integer.parseInt(s);
			System.out.println("Num is : "+num);
		}
		catch(NumberFormatException e)
		{
			e.printStackTrace();
		}

	}

}
