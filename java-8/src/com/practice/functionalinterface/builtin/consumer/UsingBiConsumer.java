package com.practice.functionalinterface.builtin.consumer;

import java.util.function.BiConsumer;
import java.util.Map;
import java.util.HashMap;

public class UsingBiConsumer {
	
	public static void main(String[] args) {
		
		Map<String, Integer> employees = new HashMap<>();
		
		// Consumer to add employees into map
		BiConsumer<String, Integer> addEmployee = (name, salary) -> employees.put(name, salary);
		
        addEmployee.accept("Vaibhav", 90000);
        addEmployee.accept("Shital", 80000);
        addEmployee.accept("Akash", 70000);
		
        // Consumer to print employees from map
        BiConsumer<String, Integer> printEmployee = (name, salary) -> System.out.println("Employee {Name: "+ name + ", Salary: " + salary + "}");
		
		employees.forEach(printEmployee);
	}

}
