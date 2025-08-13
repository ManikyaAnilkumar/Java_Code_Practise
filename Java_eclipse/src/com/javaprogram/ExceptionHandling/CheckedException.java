package com.javaprogram.ExceptionHandling;

public class CheckedException {

	public static void main(String[] args) {
		try{
			int i = 1/0; // unchecked exception
			}
		catch(ArithmeticException e) {
			e.printStackTrace();
		}
		try {
			Class.forName("Cheked");// checked exception
		}
		catch(ClassNotFoundException e) {
			//System.out.println("Class Not Found Exception");
			e.printStackTrace();
		}
		

	}

}


