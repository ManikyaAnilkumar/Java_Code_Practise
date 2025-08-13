// Find the maximum number in a list
package com.java.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Maximum {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		
		Optional<Integer> max = numbers.stream()
		.max(Integer::compareTo);
		
		if(max.isPresent())
		{
			System.out.println("Maximum from list is : "+max.get());
		}
		else
		{
			System.out.println("List is empty");
		}
		
		

	}

}
