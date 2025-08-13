package com.java.pratice.ArrayList;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Manikya");
		list.add("Ishika");
		list.add("Mansi");
		list.add("Mansi");
		list.add("Ishika");
		
		System.out.println("Before Removing Duplicates : "+list);
		
		LinkedHashSet<String> set = new LinkedHashSet<>(list);
		ArrayList<String> uniquelist = new ArrayList<String>(set);
		
		System.out.println("After Removing Duplicates : "+uniquelist);

	}

}
