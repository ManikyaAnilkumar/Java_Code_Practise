//using this()

package com.javaprogram.Constructor;

public class Book {
	 
	Book()
	{
		this("Java Programming");
	}
	
	Book(String book)
	{
		System.out.println("Book Title is : "+book);
	}
	

	public static void main(String[] args) {
		new Book();
		new Book("Python");

	}

}
