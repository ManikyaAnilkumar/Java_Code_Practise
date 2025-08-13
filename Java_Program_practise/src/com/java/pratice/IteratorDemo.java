package com.java.pratice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {

	public static void main(String[] args) {
		List<String> place = new ArrayList<String>();
		
		place.add("Daman");
		place.add("Vapi");
		place.add("Surat");
		place.add("Bidar");
		place.add("Blr");
		
		System.out.println("Places are : "+place);
		
		
		
		Iterator<String> itr = place.iterator();
		
		while(itr.hasNext())
		{
			System.out.println("Places are : "+itr.next());
		}
		place.remove("Blr");
		
		System.out.println(place);

	}

}
