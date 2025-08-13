package com.javaprogram.Oops.Inheritance;

class Vehicle{
	public void start()
	{
		System.out.println("Vehicle started");
	}
}

class Bike extends Vehicle{
	public void ride()
	{
		System.out.println("started riding bike");
	}
}
public class SingleLevel {
	public static void main(String[] args) {
		Bike b = new Bike();
		b.start();
		b.ride();
	}
}
