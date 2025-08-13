package com.javaprogram.Constructor;

class Grandparent{
	Grandparent()
	{
		System.out.println("Grandparent Constructor");
	}
}

class Parent extends Grandparent{
	Parent()
	{
		super();
		System.out.println("Parent Constructor");
	}
}

class Child extends Parent{
	Child()
	{
		super();
		System.out.println("Child Constructor");
	}
}

public class ChainConstructors {

	public static void main(String[] args) {
		//new Grandparent();
		//new Parent();
		new Child();

	}

}
