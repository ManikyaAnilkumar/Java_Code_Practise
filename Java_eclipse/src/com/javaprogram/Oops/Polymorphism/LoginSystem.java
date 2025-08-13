package com.javaprogram.Oops.Polymorphism;

public class LoginSystem {

	public void doLogin(String email, String password)
	{
		System.out.println("Login successfull through email and password");
	}
	
	private boolean doLogin(String phoneNum, int otp)
	{
		System.out.println("Login successfull through phone  and OTP");
		return false;
	}
	
	 int doLogin(String aadhar)
	{
		System.out.println("Login successfull through Aadhar card");
		return 0;
	}
	public static void main(String[] args) {
		LoginSystem user = new LoginSystem();
		user.doLogin("895524663", 123);
		user.doLogin("5856799522222");
		user.doLogin("maniya@gmail.com", "manikya");
	}

}

