package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo7 {
	public static void main(String[] args) {
		
		 ArrayList<String> names = new ArrayList<>(Arrays.asList("rahul", "sneha", "VIKAS"));

	        Stream<String> stream = names.stream();

	        Stream<String> capitalizedNames = stream.map(
	            name -> name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase()
	        );

	        List<String> output = capitalizedNames.collect(Collectors.toList());

	        System.out.println(output);

}
}
