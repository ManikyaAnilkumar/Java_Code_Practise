package com.java.ControlFlow;

import java.util.Scanner;

public class FibonacciNumber {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int n = sc.nextInt();
		
		int first = 0;
		int second = 1;
		
		for(int i =3;i<=n;i++)
		{
			int next = first+second;
			System.out.println(" "+next);
			first = second;
			second = next;
		}

	}

}
