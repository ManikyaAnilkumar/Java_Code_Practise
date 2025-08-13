package com.java.pratice.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Frequency {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>(Arrays.asList("Apple","Banana","Apple","mango","Banana"));
		
		HashMap<String, Integer> freq = new HashMap<>();
		
		for(String fruit : list)
		{
			
			freq.put(fruit, freq.getOrDefault(fruit, 0) + 1);
		}

		System.out.println("Frequencies : "+freq);
	}

}
