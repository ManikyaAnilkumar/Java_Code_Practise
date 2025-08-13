import java.util.Scanner;

class WhileLoop
{
   public static void main(String args[])
   
   {
     String user = "admin";
	 String pin = "0812";
	 int attempt =0;
	 boolean loginAttempt = false;
	 
	 Scanner sc = new Scanner(System.in);
	 
	 while(attempt <3 && !loginAttempt)
	 {
	  System.out.println("Enter Your Username :");
	  String Username = sc.next();
	  
	  System.out.println("Enter Your Password :");
	  String password = sc.next();
	  
	  if( user == Username && pin == password)
	  {
	   System.out.println("Login successful :");
	   loginAttempt = true;
	  }
	  else
	  {
	  System.out.println("you have entered Password or Username wrong :");
	   loginAttempt = false;
	  }
	 }
	 if( attempt == 2)
	 {
	 System.out.println("Your account has been locked, Try after 24hr");
	 attempt ++;
	 }
   }
}