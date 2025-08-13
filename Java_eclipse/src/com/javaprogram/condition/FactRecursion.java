package com.javaprogram.condition;

public class FactRecursion {

    int callFact(int no) {
        if (no == 0 || no == 1) {
            return 1; 
        } else {
            return no * callFact(no - 1); 
        }
    }

    public static void main(String[] args) {
        int no = 5;
        FactRecursion f = new FactRecursion(); 
        int result = f.callFact(no); 
        System.out.println("Factorial of " + no + " is: " + result);
    }
}
