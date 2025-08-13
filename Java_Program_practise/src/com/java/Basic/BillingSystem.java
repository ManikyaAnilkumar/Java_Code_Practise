package com.java.Basic;

public class BillingSystem {
	String productName;
	int quantity;
	double pricePerUnit;
	
	public BillingSystem(String productName,int quantity,double pricePerUnit)
	{
		this.productName= productName;
		this.quantity= quantity;
		this.pricePerUnit= pricePerUnit;
	}
	
	void generateBill()
	{
		double totalPrice = pricePerUnit * quantity;
		System.out.println("Product Name : "+productName);
		System.out.println("Quantity : "+quantity);
		System.out.println("Price Per Unit : "+pricePerUnit);
		System.out.println("Total : "+totalPrice);
		
	}

	public static void main(String[] args) {
		BillingSystem b1 = new BillingSystem("IPhone 14",2,75000);
		b1.generateBill();
		BillingSystem b2 = new BillingSystem("IPhone 16",5,120000);
		b2.generateBill();

	}

}
