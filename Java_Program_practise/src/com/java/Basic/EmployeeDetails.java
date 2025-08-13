package com.java.Basic;

public class EmployeeDetails {

	String name;
	int empId;
	double salary;
	
	void setData(String _name,int id,double money)
	{
		this.name= _name;
		this.empId = id;
		this.salary = money;
		
		
	}
	
	void display()
	{
		System.out.println("Employe "+ name +"Details");
		System.out.println("Employee Name : "+ name);
		System.out.println("Employee Id : "+empId);
		System.out.println("Employee Salary : "+salary);
		
	}
	public static void main(String[] args) {
		EmployeeDetails e1Details = new EmployeeDetails();
		e1Details.setData("Manikya", 124, 4530000);
		EmployeeDetails e2Details = new EmployeeDetails();
		e2Details.setData("Ishika", 125, 4530000);
		e1Details.display();
		e2Details.display();
		
	}

}
