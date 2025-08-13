package com.javaprogram.condition.For;

public class For2 {

	public static void main(String[] args) {
		int arr[]= {8,9,5,77,2,6,8,10};
		int count = 0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] %2 == 0)
			{
				count++;
			}
		}
		System.out.println("Count of even number in array is : "+count);
	}

}
