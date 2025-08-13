package com.javaprogram.CollectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<>(Arrays.asList("New York","London","Tokyo","Paris","Sydney","Toronto","Berlin","Dubai","Singapore","San Franciso"));
		ArrayList<String> newCities = new ArrayList<String>();
		for(String city : cities)
		{
			if(city.startsWith("S"))
			{
				newCities.add(city);
				
				System.out.println(city.toUpperCase());
			}
			
			
		}

	}

}
