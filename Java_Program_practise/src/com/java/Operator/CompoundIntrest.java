package com.java.Operator;

import java.util.Scanner;

public class CompoundIntrest {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Principle : ");
         int principle = sc.nextInt();
         System.out.println("Enter Rate : ");
         float rate = sc.nextFloat();
         System.out.println("Enter year : ");
         float year = sc.nextFloat();
        
         double compoundIntrest =  principle * Math.pow((1+rate), year);
         
         System.out.println("Compound Intrest is : "+compoundIntrest);

	}


}
