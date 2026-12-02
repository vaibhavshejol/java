package com.practice.functionalinterface.builtin.predicate;

import java.util.function.DoublePredicate;

public class UsingDoublePredicate {
	
	public static void main(String[] args) {
		
		DoublePredicate lessThan100 = n -> n < 100;
		
		System.out.println("Is 88 is less than 100? -> " + lessThan100.test(88));
		System.out.println("Is 278 is less than 100? -> " + lessThan100.test(278));
	}

}
