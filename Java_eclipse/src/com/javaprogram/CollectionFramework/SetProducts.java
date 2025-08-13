package com.javaprogram.CollectionFramework;

import java.util.HashSet;

public class SetProducts {

	public static void main(String[] args) {
		HashSet<String> productsList = new HashSet<String>();
		
		productsList.add("Apple");
		productsList.add("Samsung");
		productsList.add("Sony");
		productsList.add("Mi");
		productsList.add("Samsung");
		productsList.add("null");
		productsList.add("null");
		
		
		System.out.println("Products are : "+productsList);

	}

}
