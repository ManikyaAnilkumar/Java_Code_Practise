//Print all even numbers between 1 and 50.

package com.java.ControlFlow;

public class EvenNumber {

	public static void main(String[] args) {
		
		for(int i =1; i<=50;i++)
		{
			if(i % 2 ==0) {
			System.out.println(i);
		}

	}
		
		int i = 1;
		while(i % 2 == 0 && i <  50)
		{
			System.out.println(i);
		}

}
}