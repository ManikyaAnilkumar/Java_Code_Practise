package com.java.Basic;

public class StudentDetails {
    String name;
    int rollNo;
    String grade;

    //  Constructor – no return type, same as class name
    StudentDetails(String name, int rollNo, String grade) {
        this.name = name;          // Assigning value to current object's variable
        this.rollNo = rollNo;
        this.grade = grade;
    }

   
    void displayInfo() {
        System.out.println("Name   : " + name);
        System.out.println("RollNo : " + rollNo);
        System.out.println("Grade  : " + grade);
    }

    public static void main(String[] args) {
        
        StudentDetails s1 = new StudentDetails("Manikya", 101, "A");

        
        s1.displayInfo();
    }
}
