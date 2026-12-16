package com.practice.functionalinterface.builtin;


import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

class Employee{
	
	private int id;
	private String name;
	private int salary;
	
	Employee(int id, String name, int salary){
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public int getSalary() {
		return salary;
	}
	
	@Override
	public String toString() {
		return "Employee: {Id: " + id + ", Name: " + name + ", Salary: " + salary + "}";
	}
}


class IdComparator implements Comparator<Employee>{
	
	@Override
	public int compare(Employee e1, Employee e2) {
		return Integer.compare(e1.getId(), e2.getId());
	}
}


class NameComparator implements Comparator<Employee>{
	
	@Override
	public int compare(Employee e1, Employee e2) {
		return e1.getName().compareTo(e2.getName());
	}
}


class SalaryComparator implements Comparator<Employee>{
	
	@Override
	public int compare(Employee e1, Employee e2) {
		return Integer.compare(e1.getSalary(), e2.getSalary());
	}
}


public class UsingComparator {
	
	public static void main(String[] args) {
		
		List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(103, "Rahul", 50000));
        employees.add(new Employee(101, "Amit", 30000));
        employees.add(new Employee(102, "Priya", 40000));
        employees.add(new Employee(104, "Vaibhav", 90000));
        
        System.out.println("Original list:");
        employees.forEach(System.out::println);
        
        System.out.println("\nAfter sorting by Id in descending:");
        employees.sort(new IdComparator().reversed());
        employees.forEach(System.out::println);
        
        System.out.println("\nAfter sorting by salary in descending:");
        employees.sort(new SalaryComparator().reversed());
        employees.forEach(System.out::println);
        
        System.out.println("\nAfter sorting by name in descending:");
        employees.sort(new NameComparator().reversed());
        employees.forEach(System.out::println);
	}

}
