package com.javaprogram.Constructor;

class Company{
	
	Company()
	{
		System.out.println("Company Name : Cisco" );
		System.out.println("Location : Bengaluru");
	}
}

class Department extends Company{
	Department()
	{
		super();
		System.out.println("Department : IT");
	}
	
}

class Employee extends Department{
	Employee()
	{
		super();
		System.out.println("Employee Name : Manikya");
		System.out.println("Salary : 50000");
	}
}
public class RealWorldExample {
	

	public static void main(String[] args) {
		new Employee();
		
	}

}
