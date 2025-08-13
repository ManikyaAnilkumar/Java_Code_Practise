package com.javaprogram.Array;

public class ArrayDemo {


	
  public static void main(String args[])
  {
	String st = args[0];
    String products[]= new  String [5];
	System.out.println("Length of the array :"+products.length);
	
	products[0]= "Iphone"; 
	products[1]= "Samsung";
	products[2]= "Motorola";
    products[3]= "Nokia";
    products[4]= "Redmi";

    
      	
	//System.out.println("Third element of the array is :"+finProduct);
	
	System.out.println("product you have to check is :"+products[0]);
	
	
	for(int i=0; i<products.length; i++)
	{
	  if(products[i] == products[0])
	  {
	  System.out.println("product is availabe");
	  //break;
	  }
	  //else
	 // {
	//System.out.println("product not availabe");	  
	//  }
	}
  }

}