/*
 * IIB will call for object 
 * IIB will be called everytime we created object if we have 20 object IIB will be called 20 time 
 * IIB called only after object is created
 * SIB - main - IIB
 * if we have construtor then IIB then constructor

*/

package com.javaprogram.Blocks;

public class IIB {
	
	static int count = 0;
	
	{
		
			System.out.println(" IIB Started for Object : "+count);
			count = count + 1;
	}
	
	IIB(int a , int b){
	
		// super or this will be first line
		// then IIB will be called then other code or logic
		System.out.println(" constructor called ");
		
	}

	public static void main(String[] args) {
		
		IIB i = new IIB();
		IIB k = new IIB();
		IIB s = new IIB();
		System.out.println("Total object created : "+count);
	

}
}
 

