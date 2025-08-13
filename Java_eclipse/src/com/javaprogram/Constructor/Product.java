package com.javaprogram.Constructor;

public class Product {

	   String productName;
	   int productPrice;
	   int totalQty;
	   String productDescription;
	   
	   Product(String _productName, int _productPrice,int _totalQty, String _productDescription)
	   {
	    
		productName = _productName;
		productPrice = _productPrice;
		totalQty = _totalQty;
		productDescription = _productDescription;
	   
	   }
	   
	   public static void main(String[] args)
	   {
	     Product product1 = new Product("Iphone",5600,2,"Iphone Mobile");
		 Product product2 = new Product("Macbook",5000,8,"Mac Laptop");
		 
		 System.out.println("Product Name :" +product1.productName + " Price :" +product1.productPrice + " Quantity: " + product1.totalQty + " Product Description:" +product1.productDescription);
		 System.out.println("Product Name :" +product2.productName + " Price :" +product2.productPrice + " Quantity: " + product2.totalQty + " Product Description:" +product2.productDescription);
	   }
	}
