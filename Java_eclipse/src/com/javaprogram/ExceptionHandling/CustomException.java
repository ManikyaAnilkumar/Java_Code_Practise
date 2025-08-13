package com.javaprogram.ExceptionHandling;

class LowBalanceException extends Exception{
	public LowBalanceException(String message)
	{
		super(message);
	}

}

public class CustomException {

	static void checkBalance(int balance) throws LowBalanceException{
		if(balance <1000)
		{
			throw new LowBalanceException("Low balance");
		}
		else
		{
			System.out.println("Current balance : "+balance);
		}
	}
	
	public static void main(String[] args) {
		try
		{
			checkBalance(1000);
			
		}
		catch(LowBalanceException e)
		{
			e.printStackTrace();
		}

	}

}
