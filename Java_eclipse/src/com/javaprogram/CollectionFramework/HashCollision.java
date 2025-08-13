package com.javaprogram.CollectionFramework;

class name{
	
}

public class HashCollision {
    public static void main(String[] args) {
        String s1 = "manikya";     
        String s2 = "manikya";

        System.out.println("Hashcode of s1 : " + s1.hashCode());
        System.out.println("Hashcode of s2 : " + s2.hashCode());
        System.out.println("s1.equals(s2): " + s1.equals(s2));
        
    }
}
