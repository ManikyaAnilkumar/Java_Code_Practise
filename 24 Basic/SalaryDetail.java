class SalaryDetail
{
   public static void main(String args[])
   {
     int salary= SalaryDetail.twoMonthCalculate(10000, 85000);
	 System.out.println(salary);
	 
   }
   
   private static int twoMonthCalculate(int one, int two)
   {
     int total= one + two;
	 return total;
   }
   
}
   class Detail{
   
   void calculate()
   {
   SalaryDetail.twoMonthCalculate(8,9);
   }

}