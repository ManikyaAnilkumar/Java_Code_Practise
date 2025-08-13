package com.java.pratice.HashSet;

import java.util.HashSet;
import java.util.Set;

public class RetainAllDemo {

	public static void main(String[] args) {
		
		// Set 1
		Set<String> set1 = new HashSet<String>();
		set1.add("Java");
		set1.add("Python");
		set1.add("C++");

		// Set 2
		Set<String> set2 = new HashSet<String>();
		set2.add("Java");
		set2.add("C");
		set2.add("Python");

		System.out.println("Set 1: " + set1);
		System.out.println("Set 2: " + set2);

		// Retain only common elements in set2
		set2.retainAll(set1);

		// After retainAll
		System.out.println("Common Elements: " + set2);
	}
}
