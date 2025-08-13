package com.javaprogram.Oops.Inheritance;

class Company{
	public void location(String location)
	{
		
		System.out.println("Company Loaction is : "+location);
	}
}

class Department extends Company
{
	public void deptName(String name)
	{
		
		System.out.println("Department Name : "+name);
	}
}

class Employee extends Department
{
	public void empDetails(String empName)
	{
		
		System.out.println("Employee Name : "+empName);
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		Employee obj1 =new  Employee();
		obj1.deptName("IT");
		obj1.location("Daman");
		obj1.empDetails("Manikya");

	}

}
