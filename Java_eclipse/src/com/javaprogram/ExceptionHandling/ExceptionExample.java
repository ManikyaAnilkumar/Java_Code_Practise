package com.javaprogram.ExceptionHandling;

class UserAlreadyRegister extends RuntimeException
{
	UserAlreadyRegister(String message)
	{
		super(message);
	}
}

public class ExceptionExample {

	
	public static void main(String[] args) 
	{
		try
		{
			String user ="Manikya";
			if(user.equals("Manikya"))
			{
				throw new UserAlreadyRegister("User is already their in Database");
			}
		}
		catch(UserAlreadyRegister e)
		{
			e.printStackTrace();
		}
		
		

	}

}
