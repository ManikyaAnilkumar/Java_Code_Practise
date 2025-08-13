package com.javaprogram.Basic;

public class Cmd {

	public static void main(String[] args) {
		String name = args[0];
		String city = args[1];
		int id = Integer.parseInt(args[2]);
		double salary = Double.parseDouble(args[3]);
	
		
		System.out.println("Name :"+name);
		System.out.println("City :"+city);
		System.out.println("Emp id :"+id);
		System.out.println("Salary :"+salary);
		

	}

}
