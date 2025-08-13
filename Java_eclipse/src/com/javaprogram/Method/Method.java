package com.javaprogram.Method;

public class Method {
	
	public int Sum(int a,int b) 
	{
		
		return a + b;
	}

	public static void main(String[] args) {
		Method c = new Method();
		int add = c.Sum(8,9);
		System.out.println("addition if two number : "+add);
		
	}

}
