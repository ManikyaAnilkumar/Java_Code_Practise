//Write a Java program that takes 2 integers as command line arguments and prints their sum.

class Sum {
    public static void main(String[] args) {
        
        //if (args.length < 2) {
        //    System.out.println("Please provide 2 integer values as command line arguments.");
         //   return;
       // }

        
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        int sum = num1 + num2;

        System.out.println("Sum of two numbers is: " + sum);
    }
}
