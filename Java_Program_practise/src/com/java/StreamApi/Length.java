//Count how many names have length greater than 5
package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Length {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Manikya Anilkumar","Ishika sinha","Manikya A","Ishika ","Mansi singh","Mansi s");
		
	long count =	names.stream()
		.filter(name -> name.length()>5)
		.count();

	System.out.println("Names with length > 5: " + count);
	}

}
