package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo2 {

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>(Arrays.asList("raj", "meena", "vijay"));
		
		Stream<String> stream = names.stream();
     
		Stream<String> filteredname = stream.map(name -> name.toUpperCase());
		
		List<String> output = filteredname.sorted().collect(Collectors.toList());
		
		System.out.println(output);
	}

}
