package com.javaprogram.StreamAPI;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {

	public static void main(String[] args) {
		
		String s1 = "Programming";
		Set<Character> set = new HashSet<Character>();
		Set<Character>  duplicates =s1.chars().mapToObj(c -> (char) c) .filter(c -> !set.add(c).collect(Collectors.toSet()));
                
		
		System.out.println(duplicates);
		
		
		
		

	}

}
