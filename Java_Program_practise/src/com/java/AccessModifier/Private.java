package com.java.AccessModifier;

class Student{
	private String name = "Manikya";
	
	private void showName()
	{
		System.out.println("Name is : "+name);
	}
	
	public void display()
	{
		showName();
	}
}

public class Private {

	public static void main(String[] args) {
		Student s = new Student();
		s.display();
		//s.showName();  it will not work
		

	}

}
