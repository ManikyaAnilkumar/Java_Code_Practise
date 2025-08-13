package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FlatMapDemo {

    public static void main(String[] args) {
      
        List<List<Integer>> nestedList = Arrays.asList( Arrays.asList(2, 6, 5),Arrays.asList(89, 6, 7), Arrays.asList(78, 63, 40)
        );

        List<Integer> flatList = nestedList.stream() .flatMap(list -> list.stream()).collect(Collectors.toList());
        System.out.println("Nested List: " + nestedList);
        System.out.println("Flattened List: " + flatList);

        
        Optional<Integer> firstMax = flatList.stream()  .sorted(Comparator.reverseOrder())  .findFirst();

        System.out.println("Highest Element: " + firstMax.orElse(null));

        
        Optional<Integer> secondMax = flatList.stream().sorted(Comparator.reverseOrder()) .skip(1) .findFirst();

        System.out.println("Second Highest Element: " + secondMax.orElse(null));
    }
}
