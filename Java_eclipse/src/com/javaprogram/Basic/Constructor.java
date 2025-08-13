package com.javaprogram.Basic;

public class Constructor {
	String name;
	int salary;
	
	Constructor()
	{
		System.out.println("Default constructor");
	}
	
	Constructor( String _name, int _salary)
	{
		this.name=_name;
		this.salary=_salary;
		
	}
	
	void show()
	{
		System.out.println("Name : "+name);
		System.out.println("Salary : "+salary);
		
	}

	public static void main(String[] args) {
		Constructor e1=new Constructor();
		Constructor e2=new Constructor("Rani",5866);
		e2.show();

	}

}
