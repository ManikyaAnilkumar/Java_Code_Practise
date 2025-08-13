package com.javaprogram.CollectionFramework;

import java.util.ArrayList;
import java.util.List;

public class CollectionList {

	public static void main(String[] args) {
		String fruits1 = "Apple";
		String fruits2 = "Mango";
		String fruits3 = "Apple";
		String fruits4 = "Banana";
		String fruits5 = "kiwi";
		
		List<String> fruitList = new ArrayList<String>();
		
		
		fruitList.add(fruits1);
		fruitList.add(fruits2);
		fruitList.add(fruits3);
		fruitList.add(fruits4);
		fruitList.add(fruits5);
		fruitList.add(null);
		
		
		System.out.println("Fruit List :"+fruitList);
		

	}

}
