package com.java.pratice;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationDemo {

	public static void main(String[] args) {
		Vector<String> name = new Vector<String>();
		name.add("Manikya");
		name.add("ishika");
		name.add("Mansi");
		
		System.out.println("Names are : "+name);
		
		Enumeration<String> en = name.elements();
		while(en.hasMoreElements())
		{
			System.out.println(en.nextElement());
		}
	}

}
