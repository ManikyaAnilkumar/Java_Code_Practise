package com.javaprogram.ExceptionHandling;

public class MultipleException {

		public static void main(String[] args) {
			try{
				int num[]= {5,6,89,4};
				System.out.println(num[9]);
			}
			
			catch(ArrayIndexOutOfBoundsException e){
				System.out.println("Index out of bound");
			}
			
			try {
				String s = null;
				s.length();
			}
			catch(NullPointerException e) {
				
				System.out.println("Null pointer exception");
			}
			
			try {
				int a = 8/0;
			}
			catch(ArithmeticException e) {
				System.out.println("Arithmetic Exception");
			}
			catch(Exception e) {
				System.out.println("Database closing");
			}
	    
			finally {
				System.out.println("Mandatory Block");
			}
		}

	}



