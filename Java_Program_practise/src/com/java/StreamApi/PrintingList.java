//Print all elements in a list using Stream

package com.java.StreamApi;

import java.util.List;

public class PrintingList {

	public static void main(String[] args) {
		List<String> citys = List.of("Daman","Vapi","Surat","Bidar","Gulbarga","Blr","valsad");
		citys.stream()
		.forEach(city -> System.out.println(city));
	}

}
