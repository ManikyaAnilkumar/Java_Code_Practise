package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo3 {

	public static void main(String[] args) {
      ArrayList<String> names = new ArrayList<>(Arrays.asList(null,"  Deepak ", "", " Rani"));
		
		Stream<String> stream = names.stream();
     
		Stream<String> filteredname = stream.filter(name -> name != null && !name.isEmpty());
		
		Stream<String> trimStream =  filteredname.map(String :: trim);
		
		List<String> output = trimStream.sorted().collect(Collectors.toList());
		
		System.out.println(output);

	}

}
