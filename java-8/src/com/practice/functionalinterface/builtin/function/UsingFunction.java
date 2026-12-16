package com.practice.functionalinterface.builtin.function;

import java.util.function.Function;

public class UsingFunction {
	
	public static void main(String[] args) {
		
		Function<String, Integer> lengthFunction = s -> s.length();
		
		System.out.println("Vaibhav: " + lengthFunction.apply("Vaibhav"));
		System.out.println("Shejol: " + lengthFunction.apply("Shejol"));
	}

}
