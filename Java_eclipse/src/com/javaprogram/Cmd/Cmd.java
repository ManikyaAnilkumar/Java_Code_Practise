package com.javaprogram.Cmd;

public class Cmd {

	public static void main(String[] args) {
		String name = args[0];
		String location = args[1];
		int no=Integer.parseInt(args[2]);
		
		System.out.println("Name : "+name);
		System.out.println("Location : "+location);
		System.out.println("Number : "+no);
		

	}

}
