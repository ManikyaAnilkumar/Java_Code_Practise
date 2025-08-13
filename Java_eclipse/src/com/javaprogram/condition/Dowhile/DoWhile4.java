//Print the sum of numbers from 1 to 10 using do-while.

package com.javaprogram.condition.Dowhile;

public class DoWhile4 {

	public static void main(String[] args) {
		int i=0;
		int sum = 0;;
		do 
		{
			sum += i;
            i++;
		}while(i<=10);
		System.out.println("Sum is"+sum);
	}

}
