//Count the number of elements in a list

package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountElement {

	public static void main(String[] args) {
List<Integer> numbers = Arrays.asList(1,3,5,6,8,2,9,3,7,6,22,45,3,66);
		
		Long count =
				numbers.stream()
		   .count();
				
				System.out.println(count);
			
		
	

	}

}
