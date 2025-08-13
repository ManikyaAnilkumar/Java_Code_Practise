

//Create a class Rectangle with two constructors: one default and one parameterized. Calculate area using both

class Rectangle
{
  int length,width;
  
  public Rectangle()
  {
   length = 10;
   width = 5;
  }
  
  public Rectangle(int l,int w)
  {
   length = l;
   width = w;   
  }
  
  int area()
  {
   return length * width;
  }
  
  public static void main(String args[])
  {
    Rectangle R1 =  new Rectangle();
	Rectangle R2 = new Rectangle(20,10);
	
	System.out.println("Area of Rectangle for default : "+R1.area());
	System.out.println("Area of Rectangle for Parametrized : "+R2.area());
	
  }

}