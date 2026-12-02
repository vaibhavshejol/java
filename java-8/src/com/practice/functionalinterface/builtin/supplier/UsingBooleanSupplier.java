package com.practice.functionalinterface.builtin.supplier;

import java.util.function.BooleanSupplier;

public class UsingBooleanSupplier {
	
	public static void main(String[] args) {
		
		boolean gatewayStatus = true;
		
		BooleanSupplier isGatewayAvailable = () -> gatewayStatus;
		
		System.out.println(isGatewayAvailable.getAsBoolean() ? "Processing payment..." : "Payment gateway is unavailable.");
	}

}
