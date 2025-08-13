package com.javaprogram.Oops.Abstraction;


	abstract class Vehicle {
		 
		abstract void starts();

	}

	class Bike extends Vehicle{
		void starts()
		{
			System.out.println("Bike Started...");
		}
	}
public class VehicleDemo {
	public static void main(String[] args) {
		Bike b = new Bike();
		b.starts();

	}
}


