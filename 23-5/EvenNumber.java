class EvenNumber
{
  public static void main(String[] args)
  {
    int number[] = {1,3,5,7,8,9,12,45,7};
	System.out.println(" Total number in array :"+number.length);
		for (int i=0; i<number.length; i++)
		{
			if(number[i]%2==0)
			{
			System.out.println(" Even Numbers are :"+number[i]);
		    }
		}
		
  }
 }
