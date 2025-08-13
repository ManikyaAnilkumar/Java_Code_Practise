package com.java.pratice.LinkedList;

import java.util.LinkedList;

public class AddNameAtFirstndLast {

	public static void main(String[] args) {
		
		LinkedList<String> name = new LinkedList<String>();
		
        name.add("Manikya");
        name.add("Ishika");
        name.add("mansi");
        name.add("divya");

        // Adding at the end
        name.addLast("Zoya");
        
        // Adding one more name in middle for testing
        name.add("rohit");

        // Adding at the beginning
        name.addFirst("Aarav");

        System.out.println("Name : " + name);
	}
}
