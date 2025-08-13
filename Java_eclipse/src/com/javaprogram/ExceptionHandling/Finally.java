package com.javaprogram.ExceptionHandling;

public class Finally {

	public static void main(String[] args) {
		String s[] = {"Iphone", "Samsung", "Motorola", "Redmi"};
		try {
			
			System.out.println(s[0]); 
			System.out.println(s[1]); 
			System.out.println(s[2]); 
			System.out.println(s[3]); 
			System.out.println(s[4]); 
		}
		catch (Exception e) { 
			System.err.println("Invalid index! " + e);
		}
		
//		finally {
//			if(int i = 0;i<=s.length;i++) {
//				System.out.println("Continue flow");
//			}
			
		}

	}

