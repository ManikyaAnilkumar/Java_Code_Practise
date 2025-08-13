class JavaIdentifier {
    public static void main(String[] args) 
	{
	  if(args.length<3)
	  {
	   System.out.println("enter all Employee Details");
	   return;
	  }
	  
	  String employeeName = args[0];
	  int empId = Integer.parseInt (args[1]);
	  int code = Integer.parseInt(args[2]);
	  
	  System.out.println("Employee Name:"+employeeName);
	  System.out.println("Employee Id:"+empId);
	   System.out.println("Employee code:"+code);
	}
}