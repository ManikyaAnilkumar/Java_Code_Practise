package com.javaprogram.ExceptionHandling;

class InvalidMarksException extends Exception
{
	public InvalidMarksException(String message)
	{
		super(message);
	}
}

public class CustomException3 {
	
	static void setmarks(int marks) throws InvalidMarksException
	{
		if(marks>100)
		{
			throw new InvalidMarksException("Marks are invalid .. marks should not be more then 100");
		}
		else
		{
			System.out.println("Marks set to : "+marks);
		}
		
		
	}
	
	


	public static void main(String[] args) {
		try
		{
			setmarks(120);
			
		}
		catch(InvalidMarksException e)
		{
			e.printStackTrace();
		}

	}

}
