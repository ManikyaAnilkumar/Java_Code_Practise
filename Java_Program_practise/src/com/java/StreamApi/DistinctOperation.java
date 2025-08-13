package com.java.StreamApi;

import java.util.List;
import java.util.stream.Collectors;

public class DistinctOperation {

	public static void main(String[] args) {
		List<Integer> numbers = List.of(5,6,2,5,6,7,3,8,3,45,6,9,7,12,6);
		List<Integer> newList = numbers.stream()
		.distinct()
		.collect(Collectors.toList());
		
		System.out.println(newList);
		
	}

}
