package com.javaprogram.condition;

import java.util.Scanner;

public class CalculatorSwitch {

	public static void main(String[] args) {
		String option;
		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Number 1 : ");
			int n1 = sc.nextInt();
			System.out.println("Enter Number 2 : ");
			int n2 = sc.nextInt();
			System.out.println("Enter operation to performed : ");
			String sysmbol = sc.next();  
			
			int result;
			switch(sysmbol) {
			case "+": 
				result = n1 + n2;
				System.out.println("Addition of two number is : "+result);
				break;
			
			case "-": 
				result = n1 - n2;
				System.out.println("Substraction of two number is : "+result);
				break;
				
			case "*": 
				result = n1 * n2;
				System.out.println("Multiplication of two number is : "+result);
				break;
				
			case "/": 
				result = n1 / n2;
				System.out.println("Division of two number is : "+result);
				break;
				
			case "%": 
				result = n1 % n2;
				System.out.println("Modulus of two number is : "+result);
				break;
				
			default:
				 System.out.println("Invalid Operation");
				 break;
				
			}
			
			System.out.println("Do you want to continue : ");
			option= sc.next();
			}while((option.equals("Y")) || (option.equals("y")));
		
		
		
			
	}

}
