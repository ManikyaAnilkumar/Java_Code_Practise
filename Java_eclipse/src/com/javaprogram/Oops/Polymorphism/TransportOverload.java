package com.javaprogram.Oops.Polymorphism;
 
class Transport{
	void move()
	{
		System.out.println("Transport started Moving!!!");
	}
}

class Bus extends Transport{
	@Override
	void move()
	{
		System.out.println("Bus started Moving!!!");
	}
}

class Train extends Transport{
	@Override
	void move()
	{
		System.out.println("Train started Moving!!!");
	}
}

class Flight extends Transport{
	@Override
	void move()
	{
		System.out.println("Flight started Moving!!!");
	}
}


public class TransportOverload {

	public static void main(String[] args) {
		Transport t =  new Transport();
		t.move();
		Bus b = new Bus();
		b.move();
		Train tr = new Train();
		tr.move();
		Flight f = new Flight();
		f.move();
	}

}
