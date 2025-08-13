//Ask the user to enter a number greater than 100 using do-while. Keep repeating until the condition is satisfied.

package com.javaprogram.condition.Dowhile;

import java.util.Scanner;

public class DoWhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		do {
			System.out.println("Enter number greater then 100: ");
			num = sc.nextInt();
		}
		while(num<=100);
		System.out.println("Valid number: "+num);      
	}


}
