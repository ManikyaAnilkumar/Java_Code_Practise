package com.javaprogram.ExceptionHandling;

public class TryCatch {

	public static void main(String[] args) {
		try {
			String s[] = {"Iphone", "Samsung", "Motorola", "Redmi"};
			System.out.println(s[0]); 
			System.out.println(s[1]); 
			System.out.println(s[2]); 
			System.out.println(s[3]); 
			System.out.println(s[4]); 
		}
		catch (Exception e) { 
			System.err.println("Invalid index! " + e);
		}
		
		System.out.println("Continue Flow after exception....");
		
	}
}
