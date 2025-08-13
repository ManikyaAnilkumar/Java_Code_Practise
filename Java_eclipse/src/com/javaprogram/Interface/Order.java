package com.javaprogram.Interface;

interface Mymarker{
	
}
class SpecialActivity{
	 void doActivity(Order order) 
	 {
		 if(order instanceof Mymarker)
		 {
			System.out.println("Doing Special Activity"); 
		 }
		 else
		 {
			 System.err.println("You cant perform Special Activity"); 
		 }
	 }
}

 class Order implements Mymarker {

	public static void main(String[] args) {
		SpecialActivity activity = new SpecialActivity();
		Order order = new Order();
		activity.doActivity(order);
		

	}

}
