package com.javaprogram.Constructor;

public class Person {
	
	String name;
	Person(String name)
	{
		this.name = name;
		System.out.println("Name is "+name);
	}

	Person(Person p)
	{
		this.name = p.name;
		System.out.println("Copied Name : "+name);
	}
	
	public static void main(String[] args) {
		Person p1 = new Person("Manikya");
		Person p2 = new Person(p1);
		
	}

}
