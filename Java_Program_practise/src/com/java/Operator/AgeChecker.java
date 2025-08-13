package com.java.Operator;

import java.util.Scanner;

public class AgeChecker {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a Age : ");
		int age = sc.nextInt();
		
		if(age>=60)
		{
			System.out.println("You are a Senior Citizen");
		}
		else if(age>=20)
		{
			System.out.println("You are a Adult");
		}
		else if(age>=13)
		{
			System.out.println("You are a Teenager");
		}
		else
		{
			System.out.println("You are a Child");
		}
	}

}
