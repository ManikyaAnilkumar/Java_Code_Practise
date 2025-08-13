package com.javaprogram.Basic;

import java.util.Scanner;

public class OperatorAgeCheck {

	public static void main(String[] args) {
		//age = 10;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter you age :");
		int age = sc.nextInt();
		 if(age>= 18 && age <=70)
		 {
			 System.out.println("Congratulation you are elogible for Driving Lisence");
		 }
		 else
		 {
			 System.out.println("Sorry you are not elogible for Driving Lisence, Try again after some time ");
		 }
		

	}

}
