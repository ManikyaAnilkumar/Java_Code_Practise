package com.javaprogram.condition.Dowhile;

import java.util.Scanner;

public class DoWhile6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		do
		{
			System.out.println("Enter Positive Number:");
			num = sc.nextInt();
			}
		while(num>=0);
		System.out.println("negative number entere");
		
	}

}
