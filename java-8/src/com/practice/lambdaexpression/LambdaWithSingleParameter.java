package com.practice.lambdaexpression;

import java.util.function.Consumer;

interface SingleParameter{
	void print(String str);
}

public class LambdaWithSingleParameter {
	
	public static void main(String[] args) {
		
		SingleParameter spWithBraces = (s) -> System.out.println(s);
		
		spWithBraces.print("Hello world using single parameter with braces.");
		
		//Parentheses are optional when the parameter type is inferred.
		SingleParameter spWithoutBraces = s -> System.out.println(s);
		
		spWithoutBraces.print("Hello world using single parameter without braces.");
		
		Consumer<String> message = name -> System.out.println("Hello " + name);

        message.accept("Vaibhav");
	}

}
