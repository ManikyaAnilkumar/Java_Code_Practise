package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo5 {

	public static void main(String[] args) {
		
			ArrayList<String> names = new ArrayList<>(Arrays.asList("Priya", "Harish", "Kiran"));
			Stream<String> stream = names.stream();
			Stream<Integer> lenstream = stream.map(name -> name.length());
			List<Integer> output = lenstream.collect(Collectors.toList());
			System.out.println(output);

	}

}
