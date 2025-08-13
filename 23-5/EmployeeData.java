class EmployeeData
{
  public static void main(String[] args)
  {
    String employees[] = {"Manikya", "Ishika","Vruti","Ankit","Akshay","Vruti"};
	System.out.println("Total Employees in the company :"+employees.length);
	
  for(int i=0; i<employees.length; i++)
	{
	String employeeName = employees[i];
	System.out.println("Current Employee's Name :"+employeeName);
	}
  }
}
