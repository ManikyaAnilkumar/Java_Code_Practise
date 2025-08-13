package com.java.StreamApi;

import java.util.List;
import java.util.stream.Collectors;

public class OddNumber {
	public static void main(String[] args) {
		List<Integer> numbers = List.of(5,6,2,8,3,45,6,9,7,12,6);
		
		List<Integer> number = numbers.stream()
			.filter(num -> num % 2 != 0) 
		.collect(Collectors.toList());
		
		System.out.println(number);
	}
}
