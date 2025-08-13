package com.javaprogram.condition;

import java.util.Scanner;

public class TableMultiplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int table = sc.nextInt();
		//int mul = 0;
		int i;
		
		for(i= 1;i<=10;i++)
		{
		int	mul = table * i; 	
		System.out.println(table+ " * "+ i + " = "+mul);
		}
			
			
	
	}
	
}
