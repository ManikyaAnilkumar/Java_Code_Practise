package com.javaprogram.condition;

public class Condition1 {

	public static void main(String[] args) {
		int arr[] =  {5,8,78,65,88};
		for(int i=0;i<arr.length; i++)
		{
			if(arr[i] == 89)
			{
				System.out.println("Number found ");
				break;
			}
			
		}
		System.out.println("Number not found ");
	}

}
