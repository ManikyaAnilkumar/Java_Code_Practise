package com.javaprogram.StreamAPI;

import java.util.Arrays;
import java.util.List;

class Employee{
	String name;
	String dept;
	int salary;
	
	Employee(String name,String dept,int salary)
	{
		this.name = name;
		this.dept= dept;
		this.salary= salary;	
	}
	
}

public class EmployeeStreamApi {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				new Employee ("yash", "Hr",10000),
				new Employee ("Hetvi", "IT",12000),
				new Employee ("Monika", "IT",14000),
				new Employee ("Imran", "Hr",25000));

	}

}
