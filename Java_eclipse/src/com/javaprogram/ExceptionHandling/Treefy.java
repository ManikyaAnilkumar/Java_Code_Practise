package com.javaprogram.ExceptionHandling;

import java.util.HashSet;

public class Treefy {

	public static void main(String[] args) {
		HashSet<CityList> citySet = new HashSet<CityList>(64);
		
		CityList s1 = new CityList("Daman");
		CityList s2 = new CityList("Vapi");
		CityList s3 = new CityList("blr");
		CityList s4 = new CityList("hyd");
		CityList s5 = new CityList("Vapi");
		CityList s6 = new CityList("Daman");
		CityList s7 = new CityList("bidar");
		CityList s8 = new CityList("valsad");
		CityList s9 = new CityList("Daman");
		
		
		citySet.add(s1);
		citySet.add(s2);
		citySet.add(s3);
		citySet.add(s4);
		citySet.add(s5);
		citySet.add(s6);
		citySet.add(s7);
		citySet.add(s8);
		citySet.add(s9);
		
		
		System.out.println(citySet);
	}
}

class CityList
{
	String cityName;

	public CityList(String cityName) {
		super();
		this.cityName = cityName;
	}
	
	@Override
	public int hashCode() {
		return 895766;
	}
}