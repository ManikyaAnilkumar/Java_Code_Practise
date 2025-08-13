package com.javaprogram.CollectionFramework;

import java.util.ArrayList;

public class ListArray {

	public static void main(String[] args) {
		ArrayList<String> cityList = new ArrayList<String>();
		
		cityList.add("Bangalore");
		cityList.add("Hyd");
		cityList.add("Daman");
		cityList.add("Vapi");
		cityList.add("Chennai");
		
		System.out.println("City List : "+cityList);
		//cityList.add(2, "Suart"); 
		
		//cityList.remove(1);
		
		cityList.add("Bidar");
		
		
		
		System.out.println("City List : "+cityList);
		
		

	}

}
