class Result
{
  public static void main(String args[])
  {
    int marks= 101;
	
	if(marks >= 90 && marks>=100)
	{
	 System.out.println("Congrats your grade is A");
	}
	else if(marks >= 80 && marks>=89)
	{
	 System.out.println("Congrats your grade is B");
	}
	else if(marks >= 70 && marks>=79)
	{
	 System.out.println("Congrats your grade is C");
	}
	else if(marks >= 60 && marks>=69)
	{
	 System.out.println("Congrats your grade is D");
	}
	else 
	{
	 System.out.println("Failed");
	}
  }
}