package com.practice.functionalinterface.builtin.supplier;

import java.util.Random;
import java.util.function.IntSupplier;

public class UsingIntSupplier {
	
	public static void main(String[] args) {
		
		Random random = new Random();
		
		IntSupplier otpGenerator = () -> random.nextInt(900000) + 100000;
		
		System.out.println("System generated OTP: " + otpGenerator.getAsInt());
	}

}
