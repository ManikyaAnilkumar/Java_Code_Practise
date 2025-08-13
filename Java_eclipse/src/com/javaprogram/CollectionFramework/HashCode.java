package com.javaprogram.CollectionFramework;

public class HashCode {

	public static void main(String[] args) {
		//String s1 = "Manikya"; (-1794810908)
		String s1 = "Mansi"; 
		String s2 = "Ishika";
		
		System.out.println("Hashcode of S1 : "+s1.hashCode());
		System.out.println("Hashcode of S2 : "+s2.hashCode());
		System.out.println("Hashcode of S1 : "+s1.hashCode());
		

		String s3 = "Apple";
		String s4 = "Apple";
		String s5 = new String ("Apple");
		String s6 = new String ("apple");// this will return different hashcode
		
		System.out.println(s3.equals(s4));
		System.out.println(s3.equals(s5));
		System.out.println("Hashcode of S3 : "+s3.hashCode());
		System.out.println("Hashcode of S4 : "+s4.hashCode());
		System.out.println("Hashcode of S5 : "+s5.hashCode());
		System.out.println("Hashcode of S6 : "+s6.hashCode());
		
		//if two object are returning same hashcode but my object may or may not be same
	}

}
