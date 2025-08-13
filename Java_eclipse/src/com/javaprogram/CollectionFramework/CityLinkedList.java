package com.javaprogram.CollectionFramework;

import java.util.LinkedList;

public class CityLinkedList {

	public static void main(String[] args) {
		LinkedList<String> cityList = new LinkedList<String>();
		
		cityList.add("Bangalore");
		cityList.add("Mysore");
		cityList.add("Daman");
		cityList.add("Vapi");
		cityList.add("Chennai");
		
		System.out.println("City list : "+cityList);
		
		cityList.add(2, "Hyd");
		
System.out.println("Updated City List : "+cityList);

	}

}
