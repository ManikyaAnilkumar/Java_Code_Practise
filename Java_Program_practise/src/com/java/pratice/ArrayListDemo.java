package com.java.pratice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		List<String> data = new ArrayList<String>();
		
		data.add("Manikya");
		data.add(1, "5");
		data.add(null);
		data.add("c");
		data.add("Ishika");
		data.add(null);
		data.add("Ishika");
		
		
		System.out.println("Data in arrayList : "+data);
		System.out.println(data.contains("Ishika"));
		System.out.println(data.get(3));
		System.out.println(data.hashCode());
		
		
		List<String> data2 = new ArrayList<String>();
		
		data2.add("Mansi");
		data2.add("5");
		data2.add("Anilkumar");
		
		data.addAll(data2);
		System.out.println(data);
		
		data.removeAll(data2);
		System.out.println(data);
		
		System.out.println(data.size());
		
		data.set(4, "deepak");
		System.out.println(data);
		
		Iterator<String> itr = data.iterator();
	     while(itr.hasNext())
	     {
	    	 System.out.println(itr.next());
	     }
	     
	}

}
