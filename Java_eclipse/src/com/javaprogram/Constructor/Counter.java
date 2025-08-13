package com.javaprogram.Constructor;

public class Counter {

	static int inc ;
	Counter()
	{
		inc ++;
		System.out.println("Object Number : "+inc);
	}
	
	public static void main(String[] args) {
		new Counter();
		new Counter();
		new Counter();
		System.out.println("total object count "+inc);

	}

}
