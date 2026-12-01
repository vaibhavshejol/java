package com.practice.functionalinterface.builtin.predicate;

import java.util.function.Predicate;

public class UsingPredicate {
	
	public static void main(String[] args) {
		
		Predicate<Integer> evenPredicate = n -> n % 2 == 0;
		
		System.out.println("Is 4 is an even number: " + evenPredicate.test(4));
		System.out.println("Is 5 is an even number: " + evenPredicate.test(5));
	}

}
