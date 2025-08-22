package com.java.AccessModifier;

class Students{
	 public String name = "Manikya";
	
	public void showName()
	{
		System.out.println("Name is : "+name);
	}
	
	public void display()
	{
		showName();
	}
}

public class Public {

	public static void main(String[] args) {
		Students s = new Students();
		s.display();
		s.showName();

	}

}
