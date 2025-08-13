package com.javaprogram.Blocks;

public class SIB {

	static {
		System.out.println("SIB Started");
	}
	
	public void add() {
		int a = 5; 
		int b = 10;
		int result = a + b;
		System.out.println(" Addition is : "+result);
		
	}
	
	public static void main(String[] args) {
		System.out.println("main loaded");
		SIB s = new SIB();
		s.add();
		System.out.println("main loaded ended");
	}

}
 

/* SIB will be executed first just after loading class in memory 
 *  call before main method block
 *  SIB is used for class
 *  it will be called only once
 *  if we have 20 static block it will call all 20 1st
*/
