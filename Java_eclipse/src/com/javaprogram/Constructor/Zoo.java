package com.javaprogram.Constructor;

class Animal {
	Animal()
	{
		System.out.println("Animal is Created");
	}

}

class Dog extends Animal
{
	Dog()
	{
		super();
		System.out.println("Dog is Created");
	}
}

public class Zoo {

	public static void main(String[] args) {
		new Dog();

	}

}
