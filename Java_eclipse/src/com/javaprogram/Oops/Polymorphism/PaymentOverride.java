package com.javaprogram.Oops.Polymorphism;

class Notification{
	void send() {
		System.out.println("Notification Sent!!");
	}
}

class EmailNotification extends Notification{
	@Override
	void send() {
		System.out.println("Email Notification Sent!!");
	}
}

class SMSNotification extends Notification{
	@Override
	void send() {
		System.out.println("SMS Notification Sent!!");
	}
}

class PushNotification extends Notification{
	@Override
	void send() {
		System.out.println("PUSH Notification Sent!!");
	}
}


public class PaymentOverride {

	public static void main(String[] args) {
		Notification n1 = new Notification();
		n1.send();
		PushNotification n2 =  new PushNotification();
		n2.send();
		SMSNotification n3 = new SMSNotification();
		n3.send();
		EmailNotification n4 = new EmailNotification();
		n4.send();
		
		
		

	}

}
