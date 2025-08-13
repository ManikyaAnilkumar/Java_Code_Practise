//Convert a list of sentences into a list of words

package com.java.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SentencesToWord {

    public static void main(String[] args) {
        List<String> sentences = List.of(" I am Manikya", "Basically i am from Daman", "My native is karnataka");

        List<String> words = sentences.stream()
            .flatMap(sentence -> Arrays.stream(sentence.trim().split(" "))) 
            .collect(Collectors.toList());

        System.out.println(words);
    }
}
