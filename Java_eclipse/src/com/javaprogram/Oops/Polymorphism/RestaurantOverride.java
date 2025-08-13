package com.javaprogram.Oops.Polymorphism;

class Food{
	void prepare()
	{
		System.out.println("Food Started Preparing...");
	}
}

class Pizza extends Food{
	@Override
	void prepare()
	{
		System.out.println("Pizza Started Preparing...");
	}
}

class Burger extends Food{
	@Override
	void prepare()
	{
		System.out.println("Burger Started Preparing...");
	}
}

class Pasta extends Food{
	@Override
	void prepare()
	{
		System.out.println("Pasta Started Preparing...");
	}
}
public class RestaurantOverride {

	public static void main(String[] args) {
		Food c1 = new Food();
		c1.prepare();
		Pizza c2 = new Pizza();
		c2.prepare();
		Burger c3 = new Burger();
		c3.prepare();
		Pasta c4 = new Pasta();
		c4.prepare();

	}

}
