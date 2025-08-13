package com.javaprogram.CollectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo {

	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<>(Arrays.asList("New York","London","Tokyo","Paris","Sydney","Toronto","Berlin","Dubai","Singapore","San Franciso","San Franciso Bay Area","San Franciso"));
        
		Stream<String> stream = cities.stream();
	
		Stream<String> filteredStream = stream.filter(city -> city != null && city.startsWith("S") && city.length() >= 7);
		
		Stream<String> uppercCaseCity = filteredStream.map(city ->city.toUpperCase());
		
		//List<String> output = uppercCaseCity.collect(Collectors.toList());
		
		List<String> output = uppercCaseCity.sorted().collect(Collectors.toList());
		 
		System.out.println(output);
	}

}
