class AddTwoNumber
{
 public static void main(String args[])
 {
   if(args.length<2)
   {
   System.out.println(" Provide 2 values");
   return;
   }
   
   int a = Integer.parseInt(args[0]);
   int b = Integer.parseInt(args[1]);
   
   int sum = a + b;
   
   System.out.println("Sum of 2 Numbers :"+sum);
   
 }
}