//Print the multiplication table of a number (e.g., 5) using do-while.

package com.javaprogram.condition.Dowhile;

public class DoWhile5 {

	public static void main(String[] args) 
	{
		int i=1;
		int num=5;
		do
		{
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		}while(i<=10);
	}

}
