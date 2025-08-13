package com.javaprogram.Method;

public class PalindromeString {

	public static boolean palindrome(String name)
	{

		String rev = "";
		
		for(int s = name.length()-1;s>=0;s--)
		{
			rev = rev+name.charAt(s);
			
		}
		boolean ispalin = name.equalsIgnoreCase(rev);
		System.out.println(name+" is palindrome : "+ispalin);
		return ispalin;
		
	}
	public static void main(String[] args) {
		PalindromeString p = new PalindromeString();
		p.palindrome("madam");
		p.palindrome("Manikya");
	}

}
