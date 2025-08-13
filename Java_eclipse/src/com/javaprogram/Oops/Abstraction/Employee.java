package com.javaprogram.Oops.Abstraction;

abstract class EmployeeDemo{
	abstract int calculateSalary();
}

class Developer extends EmployeeDemo{
	int calculateSalary() {
		int salary = 50000;
		System.out.println("Salary of developer is : "+salary);
		return salary;
	}
}
public class Employee {

	public static void main(String[] args) {
		Developer d = new Developer();
		d.calculateSalary();

	}

}
