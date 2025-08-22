package com.java.ControlFlow;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int rev = 0;
		while (num != 0) { // Repeat until num becomes 0
            int digit = num % 10;  // Get last digit
            rev = rev * 10 + digit; // Append digit to reversed
            num = num / 10;  // Remove last digit
		}
		 System.out.println("Reversed number is : "+rev);
		
	}

}
