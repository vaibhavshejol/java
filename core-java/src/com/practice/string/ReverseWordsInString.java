package com.practice.string;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWordsInString {
	
	public static void main(String[] args) {
		
		String input = "Hello Vaibhav good morning";
		
		// Reverse each word
		String output = Arrays.stream(input.split(" "))
				.map(word -> new StringBuilder(word).reverse())
				.collect(Collectors.joining(" "));
		
		System.out.println(output);
	}

}
