package com.practice.functionalinterface.builtin.function;

import java.util.function.BiFunction;

public class UsingBiFunction {
	
	public static void main(String[] args) {
		
		BiFunction<Double, Double, Double> calculatePayment = (amount, feePercentage) -> {
			
			Double fee = amount * feePercentage/100;
			
			return amount + fee;
		};
		
		double transactionAmount = 10000.0;
		double merchantFee = 2.5;
		
		Double finalAmount = calculatePayment.apply(transactionAmount, merchantFee);
		
		System.out.println("Transaction Amount: " + transactionAmount);
		System.out.println("Merchant Fee: " + merchantFee + "%");
		System.out.println("Final Amount: " + finalAmount);
	}

}
