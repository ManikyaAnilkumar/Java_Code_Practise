package com.java.pratice.LinkedList;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) 
	{
		
		LinkedList data = new LinkedList();
		data.add("Manikya");
		data.add(23);
		data.add(null);
		data.add('c');
		data.add("Ishika");
		data.add("Manikya");
		data.add(36);
		data.add(null);
		
		System.out.println("Data : "+data);
		
		System.out.println(data.add("Mansi"));
		System.out.println(data.contains('c'));
		System.out.println(data.get(2));
		data.set(2, "divya");
		System.out.println("Data : "+data);
		data.addFirst("bhagirathi");
		System.out.println("Data : "+data);
		data.addLast("Anilkumar");
		System.out.println("Data : "+data);
		//data.clear();
		//System.out.println("Data : "+data);
		
		data.remove();
		System.out.println("Data : "+data);
		data.remove(5);
		System.out.println("Data : "+data);
		System.out.println(data.size());
		
		

	}

}
