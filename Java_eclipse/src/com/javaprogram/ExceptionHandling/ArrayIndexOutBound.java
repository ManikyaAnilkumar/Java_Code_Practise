package com.javaprogram.ExceptionHandling;

public class ArrayIndexOutBound {

	public static void main(String[] args) {
		try {
		int a[]= {5,9,6,3,7};
		
		
		System.out.println(a[9]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			//System.out.println("Accessing wrong Index");
			e.printStackTrace();
		}
	}

}
