package com.javaprogram.Cmd;

public class Multiply {

	public static void main(String[] args) {
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		 
		int result = a * b * c;
		System.out.println("Multiplication of 3 number is :"+result);

	}

}
