package com.practice.lambdaexpression;

import java.util.Arrays;
import java.util.List;

//Lambda expressions are commonly used with collections and the Stream API for filtering and transforming data.
//filter() selects names starting with A.
//map() converts matching names to uppercase.
//forEach() prints the results.

public class LambdaWithCollectionsAndStream {
	
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Vaibhav", "Shital", "Akash", "Nikita", "Naitik");
		
		names.stream()
			.filter(n -> n.startsWith("A"))
			.map(n -> n.toUpperCase())
			.forEach(System.out::println);
	}

}
