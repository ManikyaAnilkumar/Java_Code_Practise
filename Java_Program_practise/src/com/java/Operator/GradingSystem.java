package com.java.Operator;

import java.util.Scanner;

public class GradingSystem {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a percentage : ");
		float percentage = sc.nextFloat();
		
      if(percentage >=90)
      {
    	  System.out.println("Congratulation your Grade is A and,Percentage is : "+percentage);
      }
      else if(percentage >=75)
      {
    	  System.out.println("Congratulation your Grade is B and,Percentage is : "+percentage);
      }else if(percentage >=60)
      {
    	  System.out.println("Congratulation your Grade is C and,Percentage is : "+percentage);
      }else if(percentage >=30)
      {
    	  System.out.println("Congratulation your Grade is D and,Percentage is : "+percentage);
      }else
      {
    	  System.out.println("Try Hard next time and your Grade is F and,Percentage is : "+percentage);
      }
	}
}
     


