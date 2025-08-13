class Airline
{
  public static void main(String args[])
  {
  
    int price = 8000;
	String range = findrange(price);
	
	switch (range)
	 {
	case "R1":
	price = price - price*0/100;
      break;

    case "R2":
	  price = price - price*5/100;
      break;

	 default:
	  price = price - price*0/100;
      break;

	 }
	 
	 System.out.println("Final Price is : "+price);
  }
	 private static String findrange(int _amount)
	 {
	
	if(_amount<5000)
	{
	return "R1";
	}
	else if(_amount > 5000& _amount < 10000)
	{
	return "R2";
	}
	else 
	{
	return "R3";
	}
	 
	 
	 
  
  }  
}
