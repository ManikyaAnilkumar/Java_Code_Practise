package com.javaprogram.Array;

public class SumProgram {

	public static void main(String[] args) {
		int arr[] = {4,5,6,89,23,74};
		int sum=0;
		
		for(int i =0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}

		System.out.println("Sum : "+sum);
	}

}
