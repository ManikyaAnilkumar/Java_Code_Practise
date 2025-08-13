package com.javaprogram.Oops.Polymorphism;

public class StudentOverloading {

	StudentOverloading(String name)
	 {
		 System.out.println("Name : "+name);
	 }
	StudentOverloading(String name,int age)
	 {
		 System.out.println("Name : "+name);
		 System.out.println("Age : "+age);
	 }
	StudentOverloading(String name,int age,String course)
	 {
		 System.out.println("Name : "+name);
		 System.out.println("Age : "+age);
		 System.out.println("Course : "+course);
	 }
	 
	 
	public static void main(String[] args) {
//		StudentOverloading s1 = new StudentOverloading();
//		s1.student("Manikya");
//		s1.student("Manikya", 25);
//		s1.student("Manikya", 25, "Java");
		
		new StudentOverloading("Manikya");
		new StudentOverloading("Manikya",25);
		new StudentOverloading("Manikya",25,"JAVA");
		

	}

}
