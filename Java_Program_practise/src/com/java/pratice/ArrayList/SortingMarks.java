package com.java.pratice.ArrayList;

import java.util.ArrayList;
import java.util.Comparator;

class student{
	String name;
	int marks;
	
	student(String _name,int _marks)
	{
		this.marks = _marks;
		this.name = _name;
	}
	
	@Override
	public String toString()
	{
		return "Students :{Name : "+name+ ",Marks : " +marks+ " }";
	}
	
}
public class SortingMarks {

	public static void main(String[] args) {
		ArrayList<student> students = new ArrayList<>();
		students.add(new student ("Manikya",56));
		students.add(new student ("Ishika",42));
		students.add(new student ("Rani",90));
		students.add(new student ("Mansi",26));
		
		System.out.println("Before sorting :");
		for(student s : students)
		{
			System.out.println(s);
		}
		
     students.sort(Comparator.comparingInt(s -> s.marks ));
     System.out.println("After  sorting :");
		for(student s : students)
		{
			System.out.println(s);
		}
		
     
	}

}
