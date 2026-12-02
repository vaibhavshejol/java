package com.practice.functionalinterface.builtin.predicate;

import java.util.function.IntPredicate;

public class UsingIntPredicate {
	
	public static void main(String[] args) {
		
		IntPredicate evenPredicate = n -> n % 2 == 0;
		
		System.out.println("Is 4 is even number? -> " + evenPredicate.test(4));
		System.out.println("Is 5 is even number? -> " + evenPredicate.test(5));
	}

}
