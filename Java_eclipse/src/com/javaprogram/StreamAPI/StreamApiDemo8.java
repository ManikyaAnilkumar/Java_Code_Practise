package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo8 {
public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>(Arrays.asList("Nayan", "Meena", "Madam", "Ravi"));

		Stream<String> stream = names.stream();

		Stream<String> palindromes = stream.filter(name -> {
			String lower = name.toLowerCase();
			return lower.equals(new StringBuilder(lower).reverse().toString());
		});

		List<String> output = palindromes.collect(Collectors.toList());

		System.out.println(output);
	}
}
