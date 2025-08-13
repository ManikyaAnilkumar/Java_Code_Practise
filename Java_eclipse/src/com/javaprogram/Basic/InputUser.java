package com.javaprogram.Basic;

import java.util.Scanner;

public class InputUser {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name : ");
		String s = sc.next();
		System.out.println("Enter Age : ");
		int a = sc.nextInt();
		
		System.out.println("Hello " + s + ", you are " + a + " years old.");
		
	}

}
