package com.javaprogram.Oops.Polymorphism;

public class BookingSystem {
  public void User(String name) {
      System.out.println("Booking is done through Name");
  }
  
  public void User(String name, int no) {
      System.out.println("Booking is done through Name and phone num");
  }




  public static void main(String[] args) {
	  BookingSystem p1 = new BookingSystem();  
      p1.User("Manikya", 12);               
  }
}
