package com.practice.functionalinterface.builtin.supplier;

import java.util.Random;
import java.util.function.DoubleSupplier;

public class UsingDoubleSupplier {
	
	public static void main(String[] args) {
		
		Random random = new Random();
		
		DoubleSupplier cashbackGenerator = () -> 1 + random.nextDouble() * 9;
		
		double cashback = cashbackGenerator.getAsDouble();
		
		System.out.println("Cashback percentage: " + cashback + "%");
	}

}
