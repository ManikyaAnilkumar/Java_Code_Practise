package com.java.pratice;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {

	public static void main(String[] args) {
		
		List<Integer> code = new ArrayList<Integer>();
		code.add(56);
		code.add(54);
		code.add(89);
		code.add(23);
		code.add(44);
		
		System.out.println("Codes are : "+code);
		
		ListIterator<Integer> itr = code.listIterator();
		while(itr.hasNext())
		{
			System.out.println("code in forward Direction : "+itr.next());
		}
		
		
		while(itr.hasPrevious())
		{
			System.out.println("code in Previous Direction : "+itr.previous());
		}
		
		code.remove(2);
		System.out.println("After remove : "+code);
		
		code.set(2, 555);
		System.out.println("After Set method : "+code);
		
		
		

	}

}
