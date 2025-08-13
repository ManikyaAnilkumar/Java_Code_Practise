package com.java.pratice.LinkedList;

import java.util.LinkedList;

public class RemoveSpecific {

	public static void main(String[] args) {
		LinkedList<String> name = new LinkedList<String>();
		name.add("Manikya");
        name.add("Ishika");
        name.add("mansi");
        name.add("divya");

        System.out.println("Name : " + name);
        name.remove("mansi");
        System.out.println("After remove Name : " + name);
        

	}

}
