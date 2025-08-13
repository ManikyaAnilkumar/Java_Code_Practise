package com.javaprogram.ExceptionHandling;

import java.util.ArrayList;

class UserAlreadyRegisteredException extends Exception
{
	public UserAlreadyRegisteredException(String message)
	{
		super(message);
	}
}

public class CustomException2 {
		
		static ArrayList<String> registerUsers = new ArrayList<String>();
		static void registeredUsers(String userId) throws UserAlreadyRegisteredException
		{
		
		if(registerUsers.contains(userId))
		{
			throw new UserAlreadyRegisteredException("User is already Registered");
		}
		else
		{
			registerUsers.add(userId);  
            System.out.println("Successfully Registered: " + userId);
		}
		}
	

	public static void main(String[] args) {
		try
		{
			registeredUsers("Manikya");
			registeredUsers("Rani");
			registeredUsers("Manikya");
		
		}
		catch(UserAlreadyRegisteredException e)
		{
			e.printStackTrace();
		}

	}

}
