package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCase {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Manikya","Ishika","Mansi");
		
		
		List<String> uppercase = names.stream().map(name ->name.toUpperCase()).collect(Collectors.toList());
	    System.out.println(uppercase);
	}

}
