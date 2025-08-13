package com.javaprogram.CollectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {

	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<>(Arrays.asList("New York","London","Tokyo","Paris","Sydney","Toronto","Berlin","Dubai","Singapore","San Franciso"));
         
		List<String> output = cities.stream().filter(city -> city.startsWith("S")).map(word ->word.toUpperCase()).collect(Collectors.toList());
	    System.out.println(output);
	}

}
