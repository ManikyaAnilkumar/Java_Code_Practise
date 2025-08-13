package com.javaprogram.Basic;

import java.util.Scanner;

public class GreaterNum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 :");
		int a = sc.nextInt();
		System.out.println("Enter num :");
		int b = sc.nextInt();
		
		if(a > b)
		{
			System.out.println(a+"is Greater then "+b);
		}
		else
		{
			System.out.println(b+"is Greater then "+a);
		}
		
	}

}
