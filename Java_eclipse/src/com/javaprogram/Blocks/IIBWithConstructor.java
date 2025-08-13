package com.javaprogram.Blocks;

public class IIBWithConstructor {

	
	static int count = 0;
	
	{
		
			System.out.println(" IIB Started for Object : "+count);
			count = count + 1;
	}
	
	IIBWithConstructor(){
	
		// super or this will be first line
		// then IIB will be called then other code or logic
		System.out.println(" constructor called ");
		
	}

	public static void main(String[] args) {
		
		IIBWithConstructor i = new IIBWithConstructor();
		IIBWithConstructor k = new IIBWithConstructor();
		IIBWithConstructor s = new IIBWithConstructor();
		System.out.println("Total object created : "+count);
	

}
}
 

