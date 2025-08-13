package com.javaprogram.Oops.Inheritance;

class Student{
	public void basicDetails(String clgName, String location)
	{
		System.out.println(" College Details");
		System.out.println("College Name : "+clgName);
		System.out.println("College Location : "+location);
	}
}
class EngineeringStudent extends Student {
	public void enggDetails(String name,int branchId, String branchName)
	{
		System.out.println(" Engineering Student");
		System.out.println("Student Name : "+name);
		System.out.println("Branch ID: "+branchId);
		System.out.println("Branch Name : "+branchName);
	}
}

class MedicalStudent extends Student {
	public void medDetails(String name,int branchId, String branchName) {
		System.out.println(" Medical Student");
		System.out.println("Student Name : "+name);
		System.out.println("Branch ID: "+branchId);
		System.out.println("Branch Name : "+branchName);
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.basicDetails("CGPIT", "Bardoli");
		
		EngineeringStudent s2 = new EngineeringStudent();
		s2.basicDetails("NMIT", "Bardoli");
		s2.enggDetails("Manikya", 012, "CS");
		
		MedicalStudent s3 = new MedicalStudent();
		s3.medDetails("Rani", 52, "ChildDoctor");
	}

}
