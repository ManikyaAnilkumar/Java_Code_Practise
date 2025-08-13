package com.javaprogram.condition;



class ReverseNumber {
	
	
	public static void main(String[] args) {
		int no=54321;
		int reverse = 0;
		   int reminder;
		   while(no!=0)
		   {
			   reminder= no%10;
			   reverse = reverse*10+reminder;
			   no = no/10;
			 
		   }
      System.out.println("Reverse of no is : "+reverse);
	}

}
