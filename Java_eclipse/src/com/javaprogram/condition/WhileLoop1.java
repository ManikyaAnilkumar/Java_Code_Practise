package com.javaprogram.condition;

import java.util.Scanner;

public class WhileLoop1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = 0;
		
		
		while(i<=10)
		{
			System.out.println("Enter the number :");
			 i = sc.nextInt();
			 
			 if(i <=10)
			 {
				 System.out.println("Invalid input try again"); 
			 }
		}
		System.out.println("Thank you! You entered: " + i);
	}

}
