package com.javaprogram.Oops.Encapsulation;

class Employee{
	private int empId;
	private String empName;
	private double basicSalary;
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public double getBasicSalary() {
		return basicSalary;
	}
	public void setBasicSalary(int basicSalary) {
		this.basicSalary = basicSalary;
	}
	
	public double updateSalary(double percentIncrease)
	{
		if(percentIncrease>0)
		{
			basicSalary = percentIncrease + basicSalary;
		}
		else
		{
			System.out.println("Invalid percent");
		}
	}
	
}


public class Company {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
