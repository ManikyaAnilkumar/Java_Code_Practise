package com.javaprogram.Oops.Inheritance;

class Bank{
	int rate = 5;
	public void display()
	{
		System.out.println("Bank interest rate: " + rate + "%");
	}
}

class SBI extends Bank
{
	int rate = 6;
	@Override
    public void display() {
        System.out.println("SBI interest rate: " + rate + "%");
        System.out.println("Parent Bank rate: " + super.rate + "%"); // super to access parent variable
        super.display();  // also calls parent display() method
}
}
public class Super {

	public static void main(String[] args) {
		SBI s = new SBI();
        s.display();
	}

}
