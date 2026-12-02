package com.practice.functionalinterface.builtin.predicate;

import java.util.function.LongPredicate;

public class UsingLongPredicate {
	
	public static void main(String[] args) {
		
		LongPredicate incrementPredicate = n -> n <= 25000L;
		
		System.out.println("Is 20000 salary needs increment? -> " + incrementPredicate.test(20000L));
		System.out.println("Is 30000 salary needs increment? -> " + incrementPredicate.test(30000));
	}

}
