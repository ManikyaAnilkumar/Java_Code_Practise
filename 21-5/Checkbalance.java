class Checkbalance
{
   public static void main(String args[])
   {
	 System.out.println("Current balance"+balance);
     Checkbalance.min(50,1000);
	 
   }



private static void min(int balance, int minimum)
{
	
	if (balance > minimum)
	{
		 System.out.println("Insufficient Balance");
	}
    else
	{
		System.out.println("sufficient Balance");
	}
}

}