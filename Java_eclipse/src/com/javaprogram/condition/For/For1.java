package com.javaprogram.condition.For;

public class For1 {

	public static void main(String[] args) {
		int arr[]= {8,6,89,5,7,6,2,47,50,3,9,888};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] % 2 != 0)
			{
			sum=sum+arr[i];
			System.out.println("Sum of odd num is"+sum);
			}
		}
		
	}

}
