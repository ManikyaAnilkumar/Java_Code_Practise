package com.javaprogram.Basic;

public class DataTypes {

	public static void main(String[] args) {
		String name = "Manikya";
		byte age =25;
		int empid= 5;
		long phoneNo = 9586181629L;
		double salary = 38000.0;
		char grade = 'A';
		boolean isSalaryVisible = true;
		float bonus = 563.0f;
		short joinDate = 2015;
		
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Emp id :"+empid);
		System.out.println("Phone Number :"+phoneNo);
		System.out.println("Salary :"+salary);
		System.out.println("Grade :"+grade);
		System.out.println("Bonus :"+bonus);
		System.out.println("Join Date :"+joinDate);
		
		if (isSalaryVisible) {
            System.out.println("Salary (double): " + salary);
        } else {
            System.out.println("Salary is hidden by admin.");
        }
		
		
		
	}

}
