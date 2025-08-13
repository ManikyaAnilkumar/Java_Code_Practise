package com.javaprogram.CollectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListDemo2 {

	public static void main(String[] args) {
	 List<Integer> numbers = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
	  ArrayList<Integer> newList = new ArrayList<Integer>();
	  
	  for (Integer num:numbers)
	  {
		if(num%2==0) {
			int result = num * 5;
			newList.add(result);
 		}
	  }
	  
	  System.out.println(newList);
	}

}
