package com.java.Operator;

import java.util.Scanner;

public class SimpleIntrest {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter P : ");
         int p = sc.nextInt();
         System.out.println("Enter T : ");
         int t = sc.nextInt();
         System.out.println("Enter R : ");
         int r = sc.nextInt();
        
         int simpleIntrest  = (p+t+r)/100;
         System.out.println("Simple Intrest is : "+simpleIntrest);

	}

}
