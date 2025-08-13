package com.javaprogram.CollectionFramework;
import java.util.ArrayList;
import java.util.List;
public class CityList {

	public static void main(String[] args) {
//		String fruits1 = "Apple";
//		String fruits2 = "Mango";
//		String fruits3 = "Apple";
//		String fruits4 = "Banana";
//		String fruits5 = "kiwi";
		
		List<String> cityList = new ArrayList<String>();
		
		
		cityList.add("Bangalore");
		cityList.add("Daman");
		cityList.add("Vapi");
		cityList.add("Mumbai");
		cityList.add("Hyd");
		cityList.add("Chennai");
		
		
		//System.out.println("Fruit List :"+cityList);
		
		for(int index=0;index <cityList.size();index++)
		{
			String city = cityList.get(index);
			if(city.equals("Mumbai")) {
				System.out.println("Mumbai is present in list");
				break;
			}
			else
			{
				System.out.println("Mumbai is not present in list ");
			}
			
		}

	}

}


