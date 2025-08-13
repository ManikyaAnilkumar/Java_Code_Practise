package com.javaprogram.String;

public class Reverse {

	public static void main(String[] args) {
		String orignal = "Manikya";
		String reverse = " ";
		 
		for(int i= orignal.length()-1;i>=0;i--)
		{
			reverse = reverse + orignal.charAt(i);
			
		}
		System.out.println("Orignal string : "+orignal);
		System.out.println("Reversed string : "+reverse);
		
	}

}
