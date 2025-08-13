class Airline
{
  public static void main(String[] args)
  {
     int price = 5000;
	
	 if(price>=5000 && price<=10000)
		 {
			  int totalPrice = price-(price *5/100);
		   System.out.println("Congratulation You are eligible for 5% Discount And your Amount is :" + totalPrice);
		   
		 }
	 else
		 {
		 System.out.println("Sorry you are Not eligible And your Amount is :"+price);
		 }
  }
}
