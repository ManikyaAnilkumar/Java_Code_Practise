//WAP to check whether a number is prime using a method

package com.javaprogram.Method;

public class PrimeNumber {
	
	
	public static boolean prime(int num)
	{
		if(num <=1)
		{
			return false;
		}
		for(int i=2;i<=num/2;i++)
		{
			if(num%i==0)
			{
				return false;
			}
			
		}
		return true;
	}

	public static void main(String[] args) {
		
      int num=200;
      if(prime(num))
      {
    	  System.out.println("Number is prime: "+num);
      }
      else
      {
    	  System.out.println("Number is not a prime: "+num);
      }
      
	}

}
