package com.javaprogram.Oops.Encapsulation;

class Student{
	private String name;
	private int marks;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		if(marks >=0 && marks <=100)
		{
			this.marks= marks;
		}
		else {
			System.out.println("Invalid marks!! enter vali markss");
		}
	}
	
	public String getgrade() {
		if(marks>=90) {
			return "A";
		}
		else if(marks >=80) {
			return "B";
		}
		else {
			return "C";
		}
		
	}
	
}

public class School {

	public static void main(String[] args) {
		Student s = new Student();
		s.setName("Kavya");
		s.setMarks(90);
	    System.out.println("Name : "+s.getName());
	    System.out.println("Marks : "+s.getMarks());
	    System.out.println("Grade : "+s.getgrade());
	   

	}

}
