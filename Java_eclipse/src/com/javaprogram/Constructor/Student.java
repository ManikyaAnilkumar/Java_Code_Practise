package com.javaprogram.Constructor;

public class Student {

	Student()
	{
		System.out.println("Default Constructor");
	}
	
	Student(String name)
	{
		System.out.println("Name: "+name);
	
	}
	
	
	public static void main(String[] args) {
		new Student();
		new Student("Manikya");

	}

}
