package com.javaprogram.CollectionFramework;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IteratorDemo {

	public static void main(String[] args) {
		Set<String> setDemo = new HashSet<String>(); 
		setDemo.add("Manikya");
		setDemo.add("Ishika");
		setDemo.add("Mansi");
		
		System.out.println(setDemo);  

		
		for(String element : setDemo)
		{
			System.out.println("Element : " + element);
		}

		
		Iterator<String> itr = setDemo.iterator();
		
		while(itr.hasNext())  
		{
			String element = itr.next();
			System.out.println("Iterated Element: " + element);
		}
	}
}

