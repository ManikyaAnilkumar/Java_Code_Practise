package com.java.pratice.LinkedList;

import java.util.LinkedList;

public class Contains {

	public static void main(String[] args) {
		LinkedList<String> name = new LinkedList<String>();
		name.add("Manikya");
        name.add("Ishika");
        name.add("mansi");
        name.add("divya");

        
        if(name.contains("divya"))
        {
        	System.out.println("Divya Found");
        }
        else
        {
        	System.out.println("Divya Not Found");
        }
        
        name.clear();
        System.out.println(name);

	}

}
