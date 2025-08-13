package com.javaprogram.Basic;

import java.util.Scanner;

public class GreaterNum3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 :");
		int a = sc.nextInt();
		System.out.println("Enter num :");
		int b = sc.nextInt();
		System.out.println("Enter num :");
		int c = sc.nextInt();
		
		if(a > b&& a>c)
		{
			System.out.println(a+"is Greater then "+b+" and "+c);
		}
		else if(b>a && b>c)
		{
			System.out.println(b+"is Greater then "+a+" and "+c);
		}
		else
		{
			System.out.println(c+"is Greater then "+a+" and "+b);
		}

	}

}
