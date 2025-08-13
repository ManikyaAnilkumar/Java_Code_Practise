package com.javaprogram.Oops.Polymorphism;

class Employee
{
	void calculateSalary(int salary, int gst)
	{
		int totalSalary = salary + gst;
		 System.out.println("Employee Salary is : "+totalSalary);
	}
}

class Manager extends Employee
{
	@Override
	void calculateSalary(int salary, int gst)
	{
		int totalSalary = salary + gst;
		 System.out.println("Manager Salary is : "+totalSalary);
	}
}

class Developer  extends Employee
{
	@Override
	void calculateSalary(int salary, int gst)
	{
		int totalSalary = salary + gst;
		 System.out.println("Manager Salary is : "+totalSalary);
	}
}

public class EmployeeOverride {

	public static void main(String[] args) {
		

	}

}
