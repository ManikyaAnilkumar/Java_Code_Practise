package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterLength {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Manikya Anilkumar","Ishika sinha","Manikya A","Ishika ","Mansi singh","Mansi s");
		
		String newString = names.stream()
				.filter(name -> name.length() > 10)
				.reduce("", (a, b) -> a + " " + b);
		
		System.out.println(" Reduced and Filtered String : "+newString);
	}

}
