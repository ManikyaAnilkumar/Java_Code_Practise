package com.java.pratice.HashSet;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		Set s1 = new HashSet();
		s1.add("Manikya");
		s1.add(5);
		s1.add('a');
		s1.add("Rani");
		
		System.out.println(s1);
		
		Set s2 = new HashSet(s1);s1.add(null);
		s1.add(null);
		s1.add("Manikya");
		s1.add("Ishika");
		
		System.out.println(s1);
		
		System.out.println(s1.contains("Manikya"));
	}

}
