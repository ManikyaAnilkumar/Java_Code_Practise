package com.java.pratice;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class ListDemo {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<Integer>();
		
		num.add(10);
		num.add(56);
		num.add(null);
		num.add(8);
		num.add(null);
		
		System.out.println("Numbers : "+num);
		
		Iterator<Integer> itr = num.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
	}

}
