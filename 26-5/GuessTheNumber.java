import java.util.Scanner;

class GuessTheNumber
{
  public static void main(String args[])
  {
    GuessTheNumber.numberGame();
  }
  
  private static void numberGame()
  {
    int ecpectedNumber = 5;
	int userInput = 0;
	System.out.println("Please Enter the number: ");
	Scanner sc = new Scanner(System.in);
	while(userInput !=ecpectedNumber)
	{
	  userInput = sc.nextInt();
	  if(userInput == ecpectedNumber)
	  {
	  System.out.println("you won the game ");
	  }
	  else
	  {
	  System.out.println("Try again!! ");
	  }
   }
   }
  
}