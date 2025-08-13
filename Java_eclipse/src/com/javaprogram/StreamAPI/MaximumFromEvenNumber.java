package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaximumFromEvenNumber {

    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(5, 9, 3, 6, 8, 78, 6, 42);

        
        Optional<Integer> maxEven = num.stream().filter(number -> number % 2 == 0) .max((a, b) -> a - b);             
System.out.println(maxEven);
        
    }
}
