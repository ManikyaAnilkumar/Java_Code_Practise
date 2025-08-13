package com.javaprogram.Method;

public class FirstCharacter {

	public char getInitial(String name) {
		name = name.trim();
	  if(name.length()>0)
	  {
		  return name.charAt(0);
	  }else
	  {
		  return '-';
	  }
	}
	public static void main(String[] args) {
		FirstCharacter f = new FirstCharacter();
		char initial = f.getInitial("Manikya");
       System.out.println("Intitial : "+initial);
	}

}
