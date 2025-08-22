package com.java.AccessModifier;

class BMW extends Vehicle{
	public void display()
	{
		showType();
	}
}
public class Protected {

	public static void main(String[] args) {
		BMW b = new BMW();
		b.display();
		
	}

}
