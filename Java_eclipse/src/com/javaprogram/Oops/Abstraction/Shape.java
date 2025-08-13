package com.javaprogram.Oops.Abstraction;

abstract class Shape1{
	abstract void area();
	
}

class Circle extends Shape1
{
	void area()
	{
		System.out.println("Shape of the circle is Round");
	}
}

public class Shape {

	public static void main(String[] args) {
		Circle c= new Circle();
		c.area();
	}

}
