package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatterMap {

	public static void main(String[] args) {
		 List<List<Integer>> nestedList = Arrays.asList( Arrays.asList(2, 6, 5),Arrays.asList(89, 6, 7), Arrays.asList(78, 63, 40)
			        );

			        List<Integer> flatList = nestedList.stream() .flatMap(list -> list.stream()).collect(Collectors.toList());
			       
			        System.out.println("Flattened List: " + flatList);
			        

	}

}
