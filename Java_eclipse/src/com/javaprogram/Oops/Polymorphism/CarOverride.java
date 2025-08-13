package com.javaprogram.Oops.Polymorphism;

class Car{
	 void start() {
		 System.out.println("Car Started !!");
	 }
}

class ElectricCar extends Car{
	@Override
	void start() {
		super.start();
		 System.out.println("Electric Car Started !!");
	 }
}
public class CarOverride {

	public static void main(String[] args) {
		ElectricCar c = new ElectricCar();
		c.start();

	}

}
