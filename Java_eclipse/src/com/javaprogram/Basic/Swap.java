package com.javaprogram.Basic;

import java.util.Scanner;

public class Swap {
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N1 : ");
		int n1 = sc.nextInt();
		System.out.println("Enter N2 : ");
		int n2 = sc.nextInt();
		
		System.out.println("Before Swap N1 is : "+n1+"And N2 is : "+n2);
		
		n1 = n1+n2;
		n2 = n1-n2;
		n1 = n1-n2;
		
		System.out.println("After Swap N1 is : "+n1+"And N2 is : "+n2);
		
		
	}
}
