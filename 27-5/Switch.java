class Switch
{
  public static void main(String args[])
  {
  
    String bankAccount = "saving";
	int intrestRate;
	int finalAmount;
	int balance = 25000;
	switch(bankAccount){
	case "current":
	 intrestRate = 3 ;
	 finalAmount = balance * intrestRate;
      System.out.println("Intrest Amount with 3 Percent is: "+finalAmount);
      break;

    case "saving":
	 intrestRate =  5;
	 finalAmount = balance * intrestRate;
      System.out.println("Intrest Amount with 5 Percent is: "+finalAmount);
      break;	  
	 
	 default:
      System.out.println("New Account Type found");
      break;
  } 
  }  
}
