//Write a lambda expression that: Takes two integers Returns their multiplication Apply this lambda to a pair of numbers

package com.java.StreamApi;

import java.util.List;
import java.util.function.BinaryOperator;

public class ReduceMultiply {

	public static void main(String[] args) {
		BinaryOperator<Integer> multiply = (a,b) -> a*b;
		int result = multiply.apply(5, 6);
		System.out.println("Sum of two numbers : "+result);
	}

}
