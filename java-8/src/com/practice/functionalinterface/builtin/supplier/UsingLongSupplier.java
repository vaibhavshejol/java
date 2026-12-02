package com.practice.functionalinterface.builtin.supplier;

import java.util.function.LongSupplier;

public class UsingLongSupplier {
	
	public static void main(String[] args) {
		
		LongSupplier generateTxnId = () -> System.currentTimeMillis();
		
		System.out.println("Txn Id: " + generateTxnId.getAsLong());
	}

}
