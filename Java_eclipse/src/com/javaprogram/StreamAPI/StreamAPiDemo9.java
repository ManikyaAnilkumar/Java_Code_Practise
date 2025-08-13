package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPiDemo9 {
	public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>(Arrays.asList("Rita", "Manoj", "Deepa", "Rakesh"));

		Stream<String> stream = names.stream();

		Stream<String> endingWithVowel = stream.filter(name -> {
			char lastChar = Character.toLowerCase(name.charAt(name.length() - 1));
			return lastChar == 'a' || lastChar == 'e' || lastChar == 'i' || lastChar == 'o' || lastChar == 'u';
		});

		List<String> output = endingWithVowel.collect(Collectors.toList());

		System.out.println(output);
	}
}