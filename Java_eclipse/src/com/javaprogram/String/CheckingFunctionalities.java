package com.javaprogram.String;

public class CheckingFunctionalities {

	public static void main(String[] args) {
		String s1 = "Manikya";
		String s2 = "Manikya";
		String s3 = new String("Manikya");
		String s5 = "Anilkumar";
		String s6 = new String("Anilkumar");
		
		
		// checking ==
		System.out.println(s1==s2);
		System.out.println(s1==s3);

		
		//Checking .euqals
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		
		
		//without intern()
		System.out.println(s1==s3);
		System.out.println(s5==s6);
		
		// .inter()
		//String s4= s3.intern();
		//System.out.println(s1==s4);
		//String s7= s6.intern();
		//System.out.println(s5==s7);
		
		// .inter()
		s3=s3.intern();                                                                                                              
		System.out.println(s1==s3);
		s6=s6.intern();
		System.out.println(s5==s6);
		
		
		
	}

}
