package com.java.AccessModifier;

class Student1{
	 String name = "Manikya";
	
	 void showName()
	{
		System.out.println("Name is : "+name);
	}
	
	public void display()
	{
		showName();
	}
}

public class Default {

	public static void main(String[] args) {
		
			Student1 s = new Student1();
			s.display();
			s.showName();

	}

}
