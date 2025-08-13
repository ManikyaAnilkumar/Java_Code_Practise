import java.util.Scanner;

class Atm
{
  public static void main(String args[])
  {
     
	  int expectedPin = 1208;
	  int attempt =0 ;
	  boolean pinEnteredSuccess = false;
	  
	  Scanner sc = new Scanner(System.in);
	  while(attempt <3 &&  !pinEnteredSuccess)
	  {
	   System.out.println(" Enter your pin");
	   int actualPin = sc.nextInt();
	   
	   if(actualPin == expectedPin)
	   {
		   System.out.println(" Entered Right PIN");
		   pinEnteredSuccess = true;
	   }
	   else
	   {
	         System.out.println(" you have entered wrong pin ");
             attempt =attempt+1;	   
	   }
	   
	   }
	   
	   if(attempt==3)
	   {
	        System.out.println(" your account has been blocked");	   
	   }
  }
  
}
