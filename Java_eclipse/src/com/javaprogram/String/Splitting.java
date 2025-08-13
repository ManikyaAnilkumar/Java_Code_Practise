package com.javaprogram.String;

public class Splitting {

	public static void main(String[] args) {
		String text = "Manikya Anilkumar";
        String[] words = text.split(" ");  

        for (String word : words) {
            System.out.println(word);
        }
	}

}
