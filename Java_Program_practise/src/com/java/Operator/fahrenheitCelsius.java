package com.java.Operator;

import java.util.Scanner;

public class fahrenheitCelsius {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Converting Fahrenheit to celsius");
		System.out.println("Enter Fahrenheit degree : ");
		float fahrenheit = sc.nextFloat();
		
		float celsius = (fahrenheit - 32) * 5.0f / 9.0f;
		
		System.out.println("Your Temprature is : "+celsius +"c");
		
		

	}

}
