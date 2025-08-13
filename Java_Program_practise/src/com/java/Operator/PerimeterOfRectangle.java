package com.java.Operator;

import java.util.Scanner;

public class PerimeterOfRectangle {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter A : ");
         double a = sc.nextDouble();
         System.out.println("Enter B : ");
         double b = sc.nextDouble();
         System.out.println("Enter C : ");
         double c = sc.nextDouble();
         System.out.println("Enter D : ");
         double d = sc.nextDouble();
         
         double rectangle = a+b+c+d;
         
         System.out.println("Perimeter of a  Rectangle is : "+rectangle);
	}

}
