//Convert an array of strings into a stream and print each string to the console.

package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;

public class StringToStream {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Manikya","Ishika","Mansi");
		names.stream().forEach(name -> System.out.println(name));

	}

}
