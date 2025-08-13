package com.javaprogram.Oops.Inheritance;

 class sendEmail {

	public void sendEmailToUsers(String fromMail, String toEmail, String emailBody)
	{
		System.out.println("EmailSender.sendEmailToUser() : from " +fromMail +",to " +toEmail +"Email body "+emailBody);
	
    }
}
public class SendStoreEmail extends sendEmail
{
	public static void main(String[] args) {
	SendStoreEmail email = new SendStoreEmail();
	email.sendEmailToUsers("manikya@gmail.com ", "rani@gmail.com ", "Please check items ");
	
	}

}


