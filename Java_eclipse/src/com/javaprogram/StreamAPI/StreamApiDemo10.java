package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo10 {
	public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>(Arrays.asList("Amit Kumar", "Sita Ram", "Vijay"));

		Stream<String> stream = names.stream();

		Stream<String> replacedSpaces = stream.map(name -> name.replace(" ", "_"));

		List<String> output = replacedSpaces.collect(Collectors.toList());

		System.out.println(output);
	}
}
