package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Minimum {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		
	Optional<Integer>min =	numbers.stream()
		.min(Integer::compareTo);
		
		if(min.isPresent())
		{
			System.out.println("Minimum number is : "+min.get());
		}
		else
		{
			System.out.println("List is empty");
		}

	}

}
