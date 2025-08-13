//Write a Java program that takes two numbers and an operator (+, -, *, /) as input using Scanner and performs the corresponding operation.
import java.util.Scanner;
public class Calculator
{
public static void main (String args[])
{
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter number 1 : ");
 int num1 =sc.nextInt();
 System.out.println("Enter number 2 : ");
 int num2 = sc.nextInt();
 
 int sum = num1 + num2;
 int sub = num1 - num2;
 int mul = num1 * num2;
 int div = num1 / num2;
  
 System.out.println("Addition of Two number is : "+sum);
 System.out.println("Substraction of Two number is : "+sub);
 System.out.println("Multiplcation of Two number is : "+mul);
 System.out.println("Division of Two number is : "+div);
 
}

}