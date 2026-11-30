package com.practice.lambdaexpression;

import java.util.function.BiPredicate;

import com.practice.functionalinterface.Calculator;

public class LambdaWithMultiParameter {
	
	public static void main(String[] args) {
		
		//A multiple-parameter lambda accepts two or more inputs. Parentheses are mandatory.
		
		Calculator addition = (a, b) -> a + b;
		
		Calculator multiplication = (a, b) -> a * b;
		
		Calculator subtraction = (a, b) -> a - b;
		
		System.out.println("Addition: " + addition.calculate(10, 5));
		
		System.out.println("Multiplication: " + multiplication.calculate(10, 5));
		
		System.out.println("Subtraction: " + subtraction.calculate(10, 5));
		
		BiPredicate<Integer, Integer> biPredicate = (a, b) -> a > b;
		
		System.out.println("Is 10 is greter than 5: " + biPredicate.test(10, 5));
	}

}
