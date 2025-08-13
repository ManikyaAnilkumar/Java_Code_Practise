//Given a list of integers, return a list of only even numbers.


package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenOdd {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
		List<Integer> newlist =numbers.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());
        System.out.println(newlist);
	}

}
