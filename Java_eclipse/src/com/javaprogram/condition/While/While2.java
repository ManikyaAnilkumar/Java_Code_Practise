package com.javaprogram.condition.While;

import java.util.Scanner;

public class While2 {

	public static void main(String[] args) {
		
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter a number:");
     int num = sc.nextInt();
     int count=0;
     
     while(num!=0)
     {
    	 num=num/10;// remove last digit
    	 count++;
     }
     System.out.println("Total Digits:"+count);
	}

}
