package com.javaprogram.Oops.Polymorphism;

class Animal
{
	void sound()
	{
		System.out.println("Sound of Animal");
	}
}

class Dog extends Animal
{
	@Override
	void sound()
	{
		System.out.println("Sound of Dog");
	}
}

class Cat extends Animal
{
	@Override
	void sound()
	{
		System.out.println("Sound of Cat");
	}
}

public class AnimalOverride {

	public static void main(String[] args) {
		Animal A = new Animal();
		A.sound();
		Animal A1 = new Dog();
		A1.sound();
		Animal A2 = new Cat();
		A2.sound();
	}

}
