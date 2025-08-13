package com.javaprogram.ExceptionHandling;

class UserAlreadyRegister extends RuntimeException
{
	UserAlreadyRegister(String message)
	{
		super(message);
	}
}

public class ThrowsExample {

	public static void checkUser(String user) throws UserAlreadyRegister {
		if (user.equals("Manikya")) {
			throw new UserAlreadyRegister("User is already in the Database");
		}
	}
	
	public static void main(String[] args) {
		try {
			String user = "Manikya";
			checkUser(user);  
		} catch (UserAlreadyRegister e) {
			e.printStackTrace();
		}
	}
	
}
