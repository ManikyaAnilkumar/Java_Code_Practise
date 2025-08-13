//Find the average of all numbers in a list
package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Average {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		
		OptionalDouble number = numbers.stream()
		.mapToInt(Integer::intValue)
		.average();

		if(number.isPresent())
		{
			System.out.println(number.getAsDouble());
		}
		else
		{
			System.out.println("List is empty");
		}
	}

}
