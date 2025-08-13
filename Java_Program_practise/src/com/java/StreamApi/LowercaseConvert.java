//Convert all names in a list to lowercase
package com.java.StreamApi;

import java.util.List;
import java.util.stream.Collectors;

public class LowercaseConvert {
	public static void main(String[] args) {
	List<String> citys = List.of("Daman","Vapi","Surat","Bidar","Gulbarga","Blr","valsad");
	
	List<String> lowerCity =  citys.stream()
	.map(String ::toLowerCase)
	.collect(Collectors.toList());
	
	System.out.println(lowerCity);
	}
}
