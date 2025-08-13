package com.javaprogram.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo6 {
		public static void main(String[] args) {
			
				ArrayList<String> names = new ArrayList<>(Arrays.asList("Isha", "Aman", "Nikita", "Surya"));
				Stream<String> stream = names.stream();
				Stream<String> filteredname = stream.filter(name -> name.toLowerCase().contains("i"));
				
				List<String> output = filteredname.collect(Collectors.toList());
				System.out.println(output);

		}

	}

