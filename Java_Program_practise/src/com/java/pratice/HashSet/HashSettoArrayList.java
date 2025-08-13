package com.java.pratice.HashSet;

import java.util.ArrayList;
import java.util.HashSet;

public class HashSettoArrayList {

	public static void main(String[] args) {
		HashSet<String> hs1 = new HashSet<String>();
		hs1.add("manikya");
		hs1.add("Ishika");
		hs1.add("Mansi");
		hs1.add("divya");
		
		ArrayList<String> a1 = new ArrayList<String>(hs1);
		a1.add("anilkumar");
		
		System.out.println(a1);

	}

}
