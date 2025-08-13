package com.java.pratice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetDemo {

	public static void main(String[] args) {
		Set<String> names = new HashSet<String>();
		names.add("Manikya");
		names.add("Ishika");
		names.add("Mansi");
		names.add("Manikya");
		names.add("Null");
		names.add("Null");
		
		System.out.println("Names : "+names);
		
		Iterator<String> itr = names.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}

	}

}
