// Print all names starting with the letter "A"

package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PrintingString {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Manikya","Anilkumar","Ishika","Anjali","Anjana","Teju");
		
		names.stream()
		.filter(name -> name.startsWith("A"))
		//.collect(Collectors.toList());
		.forEach(System.out::println);
	}

}
