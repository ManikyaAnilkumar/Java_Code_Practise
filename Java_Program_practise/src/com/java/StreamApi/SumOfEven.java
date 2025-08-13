//Find the sum of even numbers in a list

package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;

public class SumOfEven {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		
		int sum = numbers.stream()
		.filter(num -> num % 2 == 0)
		.mapToInt(Integer::intValue)
		.sum();
		
		System.out.println(sum);
       		

	}

}
