package com.practice.functionalinterface.builtin.supplier;

import java.util.Random;
import java.util.function.Supplier;

public class UsingSupplier {
	
	public static void main(String[] args) {
		
		Supplier<Integer> otpSupplier = () -> new Random().nextInt(900000) + 100000;
		
		System.out.println("Generated OTP: " + otpSupplier.get());
	}

}
