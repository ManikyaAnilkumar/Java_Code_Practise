//WAP asking the user to enter a password (e.g., "admin123") using do-while, and keep asking until they enter the correct one.

package com.javaprogram.condition.Dowhile;

import java.util.Scanner;

public class DoWhile3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        String password;

        do {
            System.out.print("Enter password: ");
            password = sc.nextLine();
        } while (!password.equals("admin123"));

        System.out.println("Access granted!");
}
}
