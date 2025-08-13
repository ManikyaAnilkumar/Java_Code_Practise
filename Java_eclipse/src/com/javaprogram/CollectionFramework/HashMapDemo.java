package com.javaprogram.CollectionFramework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry; 

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<String, String> details = new HashMap<String, String>();

		details.put("Manikya", "Anilkumar");
		details.put("Manikya", "Bhagirathi"); 
		details.put("Ishika", "Sinha");
		details.put("Mansi", "Singh");
		details.put(null, "nothing"); 
		details.put(null, "nothing");  // overwritten

		System.out.println("Details : " + details);

		Iterator<Entry<String, String>> itr = details.entrySet().iterator();

		while (itr.hasNext()) {
			Entry<String, String> entry = itr.next();
			System.out.println(entry.getKey() + " " + entry.getValue()); 
		}
	}
}
