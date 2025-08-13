package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Highest3Number {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(2,6,3,8,9,78,5,10);
		
		List<Integer> list = num.stream().sorted(Comparator.reverseOrder()).skip(2).collect(Collectors.toList());
	  System.out.println(list);
	}

}
