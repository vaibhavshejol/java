package com.practice.string;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {
	
	public static void main(String[] args) {
		
		String input = "Hello world from java";
		String words[] = input.split(" ");
		
		// Reverse string
		List<String> wordList = List.of(words);
		String reversed = String.join(" ", wordList.reversed());
		System.out.println(reversed);
		
		// Reverse using Stream
		String reversedUsingStream = Arrays.stream(input.split(" "))
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> {
                            Collections.reverse(list);
                            return String.join(" ", list);
                        }
                ));

        System.out.println(reversedUsingStream);
        
        String reversedUsingIntStream = IntStream.range(0, words.length)
        		.mapToObj(i -> words[words.length -1 -i])
        		.collect(Collectors.joining(" "));
        
        System.out.println(reversedUsingIntStream);
	}

}
