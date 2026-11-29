package com.practice.shared;

import java.util.Objects;

public class Employee {
	
	private int id;
	private String name;
	
	public Employee(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(this == obj) return true;
		
		if(!(obj instanceof Employee)) return false;
		
		Employee emp = (Employee) obj;
		
		return this.id == emp.id;
	}
	
	@Override
	public String toString() {
		return "Employee{id=" + id + ", name='" + name + "'}";
	}
}
