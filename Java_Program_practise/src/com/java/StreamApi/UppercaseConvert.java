//Print all elements in a list using Stream

package com.java.StreamApi;

import java.util.List;
import java.util.stream.Collectors;

public class UppercaseConvert {

	public static void main(String[] args) {
		List<String> citys = List.of("Daman","Vapi","Surat","Bidar","Gulbarga","Blr","valsad");
		
		List<String> upperCity = citys.stream()
		//.map(city -> city.toUpperCase())
		.map(String ::toUpperCase)
		.collect(Collectors.toList());
		
		System.out.println(upperCity);
		

	}

}
