package com.practice.steam.api;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import com.practice.shared.Employee;

public class SortEmployeeInMap {
	
	public static void main(String[] args) {
		
		Map<Employee, String> inputMap = new HashMap<>();
		
		inputMap.put(new Employee(1, "abc"), "10000");
		inputMap.put(new Employee(2, "def"), "40000");
		inputMap.put(new Employee(3, "ghi"), "20000");
		inputMap.put(new Employee(4, "jkl"), "90000");
		inputMap.put(new Employee(1, "mno"), "70000");
		
		System.out.println("Original map");
		
		inputMap.forEach((e, s) -> System.out.println(e + " Salary: " + s));
		
		System.out.println("\nSorted map");
		
		Map<Employee, String> sortedMap = inputMap.entrySet()
		.stream()
		.sorted(Comparator.comparingDouble(
				(Map.Entry<Employee, String> entry) -> Double.parseDouble(entry.getValue())
				).reversed())
		.collect(Collectors.toMap(
				Map.Entry::getKey,
				Map.Entry::getValue,
				(oldValue, newValue) -> oldValue,
				LinkedHashMap::new));
		
		sortedMap.forEach((e, s) -> System.out.println(e + " Salary: " + s));
	}
}
