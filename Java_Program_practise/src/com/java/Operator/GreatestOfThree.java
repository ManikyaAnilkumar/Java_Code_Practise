package com.java.Operator;

import java.util.Scanner;

public class GreatestOfThree {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a Number1 : ");
		int num1 = sc.nextInt();
		System.out.println("Enter a Number2 : ");
		int num2 = sc.nextInt();
		System.out.println("Enter a Number3 : ");
		int num3 = sc.nextInt();
		
		if(num1 >= num2&& num1>=num3)
		{
			System.out.println(num1+" is Greater then "+num2 +"and" +num3);
		}
		else if(num2>=num1&& num2>=num3)
		{
			System.out.println(num2+" is Greater then "+num1 +"and" +num3);
		}
		else
		{
			System.out.println(num3+" is Greater then "+num1 +"and" +num2);
		}
		

	}

}
