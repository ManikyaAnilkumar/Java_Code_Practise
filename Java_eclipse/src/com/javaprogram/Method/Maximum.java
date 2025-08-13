// WAP to find the maximum of 3 numbers using a method

package com.javaprogram.Method;

public class Maximum {
	int num1 ;
	int num2;
	int num3;
	
	public static int max(int num1,int num2,int num3)
	{
		if(num1>=num2 && num1>=num3)		
		{
			return num1;
		}
		else if(num2>=num1 && num2>=num3)
		{
			return num2;
		}
		else {
			return num3;
		}
	}
	public static void main(String[] args) {
		
		int findMax = max(10,20,85);
		System.out.println("Maximum number is : "+findMax);
		
		
	}

}
