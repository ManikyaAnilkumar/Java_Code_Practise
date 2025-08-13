package com.java.Operator;

import java.util.Scanner;

public class AreaOfTriangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Base :");
		double base = sc.nextDouble();
		System.out.println("Enter Height :");
		double height = sc.nextDouble();
        
		double areaOfTriangle = 0.5*base*height;
		System.out.println(" Area Of traingle is : "+areaOfTriangle);
	}

}
