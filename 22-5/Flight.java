class Flight
{
  public static void main(String[] args)
  {
    int price = 19000;
	int totalPrice = (price-(price *5/100));
	int totalPrice1 = (price-(price *3/100));
	
	 if(price>=5000 && price<=10000)
		 {
			
		 System.out.println("Congratulation You are eligible for 5% Discount And your Amount is :" + totalPrice);
		   
		 }
		
		else if (price >= 10000 && price <= 20000)
			{
            
            System.out.println("Congratulation You are eligible for 3% discount of " +totalPrice1);
			
			}
	 else
		 
		 {
			 
		 System.out.println("Sorry you are Not eligible");
		 
		 }
  }
  
}
