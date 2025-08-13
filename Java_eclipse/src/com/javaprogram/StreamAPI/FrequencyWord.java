package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyWord {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("This","is","a","from","from","from","Bangalore","Daman","Bangalore","is","a");

		Map<String, Long> outMap = words.stream().collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(outMap);
	}

}
