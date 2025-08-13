package com.javaprogram.Oops.Polymorphism;

class Name { 
    public void User(String name) {
        System.out.println("Booking is done through Name");
    }
}


class Phone extends Name {
    
    public void User(String name) {
        System.out.println("Booking is done through Name and phone num");
    }
}


public class Overriding {
    public static void main(String[] args) {
        
        
        Phone p1 = new Phone(); 
        p1.User("Manikya");
        Name p2 = new Name(); 
        p2.User("Rani");
        Name p3 = new Phone(); 
        p3.User("Ishika");  
    }
}
