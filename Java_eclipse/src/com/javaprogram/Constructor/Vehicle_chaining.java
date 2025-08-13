package com.javaprogram.Constructor;
class Vehicle {

	Vehicle()
	{
		System.out.println("Vehicle Created");
	}
	
	Vehicle(String type)
	{
		System.out.println("Vehichle Type : "+type);
	}
	
}

class Car extends Vehicle
{
	Car()
	{
		super("car");
		System.out.println("Car Started");
	}
	
}


public class Vehicle_chaining {

	public static void main(String[] args) {
		new Car();

	}

}
