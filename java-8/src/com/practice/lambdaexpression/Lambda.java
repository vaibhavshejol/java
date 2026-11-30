package com.practice.lambdaexpression;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Lambda {
	
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		Predicate<Integer> oddPredicate = n -> n % 2 == 1;
		Predicate<Integer> evenPredicate = n -> n % 2 == 0;
		
		List<Integer> oddNumbers = numbers.stream()
				.filter(oddPredicate)
				.collect(Collectors.toList());
		
		List<Integer> evenNumbers = numbers.stream()
				.filter(evenPredicate)
				.collect(Collectors.toList());
		
		System.out.println("Original numbers: " + numbers);
		System.out.println("Odd numbers: " + oddNumbers);
		System.out.println("Even numbers: " + evenNumbers);
		
		
		// Using partioningBy() to use only one Stream
		
		Map<Boolean, List<Integer>> partitioningByMap = numbers.stream()
				.collect(Collectors.partitioningBy(evenPredicate));

		System.out.println("Odd numbers using partitioningBy() false: " + partitioningByMap.get(false));
		System.out.println("Even numbers using partitioningBy() true: " + partitioningByMap.get(true));
		
		
		// Using groupingBy to use only one Stream
		
		Function<Integer, Integer> findReminder = n -> n % 2;
		
		Map<Integer, List<Integer>> groupingByMap = numbers.stream()
				.collect(Collectors.groupingBy(findReminder));
		
		System.out.println("Odd numbers using groupingBy() 1: " + groupingByMap.get(1));
		System.out.println("Even numbers using groupingBy() 0: " + groupingByMap.get(0));
	}

}
