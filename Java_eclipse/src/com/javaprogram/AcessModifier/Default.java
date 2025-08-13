package com.javaprogram.AcessModifier;

class Default {
	String name = "Manikya";
	int age = 25;
	void details(String name,int age) {
		System.out.println("Details : ");
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}

	public static void main(String[] args) {
	Default d = new Default();
	d.details("Manikya",25);
	System.out.println("Name : "+d.name+" Age :  "+d.age);
	
	}
}
