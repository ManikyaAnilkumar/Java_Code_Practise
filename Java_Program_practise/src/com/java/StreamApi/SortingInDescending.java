//Sort a list of numbers in descending order
package com.java.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingInDescending {

	public static void main(String[] args) {
List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		
		List<Integer> number = numbers.stream()
		.sorted(Comparator.reverseOrder())
		.collect(Collectors.toList());
		
		System.out.println(number);

	}

}
