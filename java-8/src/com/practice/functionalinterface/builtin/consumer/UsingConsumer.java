package com.practice.functionalinterface.builtin.consumer;

import java.util.function.Consumer;

public class UsingConsumer {
	
	public static void main(String[] args) {
		
		Consumer<String> consumer = s -> System.out.println("Hello: " + s);
		
		consumer.accept("Vaibhav");
	}

}
