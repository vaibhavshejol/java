package com.practice.lambdaexpression;

public class LambdaWithZeroParameter {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("Current thread: " + Thread.currentThread().getName());
		
		Runnable task = () -> System.out.println("Executing task thread: " + Thread.currentThread().getName());
		
		
		Thread t1 = new Thread(task);
		
		t1.start();
		t1.join();

	}

}
