
//Create a class Employee with a constructor to initialize name and salary. Display the employee details.


class Employee
{
 String name;
 double salary;
 
 public Employee(String _name, double _salary)
 {
  name = _name;
  salary = _salary;
 
 }
 
 public static void main(String args[])
 {
   Employee Emp1 = new Employee("Manikya",45000.0);
   Employee Emp2 = new Employee("Rani",85900.0 );
   
   System.out.println("Employe Details: ");
   System.out.println("Employee Name: "+Emp1.name + " Salary :"+Emp1.salary);
    System.out.println("Employee Name: "+Emp2.name + " Salary :"+Emp2.salary);
   
 }
 
 

}