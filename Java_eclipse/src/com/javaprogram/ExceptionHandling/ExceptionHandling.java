package com.javaprogram.ExceptionHandling;

public class ExceptionHandling {

	public static void main(String[] args) {
		try{
			int num[]= {5,6,89,4};
			System.out.println(num[2]);
		
		String s = null;
		s.length();
		
		int a = 3 + 4;
		
		}
		
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Index out of bound");
		}
		catch(NullPointerException e) {
			
			System.out.println("Null pointer exception");
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}
		catch(Exception e) {
			System.out.println("catch Block");
		}
    
		finally {
			System.out.println("Database closing");
		}
	}

}
