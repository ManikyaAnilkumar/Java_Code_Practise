//Merge Two ArrayLists Without Duplicates

package com.java.pratice.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class MergedWithoutDuplicates {

	public static void main(String[] args) {
		
		ArrayList<Integer> list1 = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5));
		ArrayList<Integer> list2 = new ArrayList<Integer>(Arrays.asList(3,4,5,6,7));
		
		System.out.println("Array 1 : "+list1);
		System.out.println("Array 2 : "+list2);
		
		HashSet<Integer> merged = new HashSet<Integer>();
		merged.addAll(list1);
		merged.addAll(list2);
		
		System.out.println("Both Array without Duplicate and merged : "+merged);
	}

}
