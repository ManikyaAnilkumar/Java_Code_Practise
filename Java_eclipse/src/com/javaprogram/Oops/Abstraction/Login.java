package com.javaprogram.Oops.Abstraction;

public class Login {
      
	 public void checkPassword(String pwd) {
		if (isValid(pwd)) 
		{
			if (pwdMatch(pwd))
			{
				System.out.println("Password is valid");
			}
			else
				{
				System.out.println("Password is not valid  as it contain special charcter");
				}
		}
		else
		{
			System.out.println("password is not valid as it is long" );
		}
	 }
      
      
   private boolean isValid(String pwd)
   {
	   return pwd.length() <=10;
   }
   
   private boolean pwdMatch(String pwd)
   {
	   return pwd.matches("[a-zA-Z0-9]+");
   }
   
   
   
}