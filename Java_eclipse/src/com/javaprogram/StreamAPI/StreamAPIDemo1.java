package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPIDemo1 {

	public static void main(String[] args) {
		
			ArrayList<String> names = new ArrayList<>(Arrays.asList("Amit", "Ajay", "Anjali", "Ravi"));
			
			Stream<String> stream = names.stream();
			
			Stream<String> filteredname = stream.filter(name -> name.startsWith("A"));
			
			List<String> output = filteredname.sorted().collect(Collectors.toList());
			
			System.out.println(output);
			
	}

}
