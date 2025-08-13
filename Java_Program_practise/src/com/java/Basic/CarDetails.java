package com.java.Basic;

public class CarDetails {

	String brand;
	String model;
	int mileage;
	
	public CarDetails(String brand,String model,int mileage)
	{
		this.brand= brand;
		this.model= model;
		this.mileage = mileage;
	}
	
	void carSpecification()
	{
		System.out.println("Brand name : "+brand);
		System.out.println("Model name : "+model);
		System.out.println("Mileage : "+mileage);
	}
	
	public static void main(String[] args) {
		CarDetails c1 = new CarDetails("BMW","nd5",5);
		c1.carSpecification();
	}

}
