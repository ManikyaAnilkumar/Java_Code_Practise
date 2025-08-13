// Print square of each number in a list

package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareOfNum {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		List<Integer> number =	numbers.stream()
		.map(num -> num*num)
		.collect(Collectors.toList());
		
		System.out.println(number);
		
		

	}

}
