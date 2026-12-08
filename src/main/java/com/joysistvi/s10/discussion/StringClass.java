package com.joysistvi.s10.discussion;
import java.util.Scanner;
public class StringClass {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registeredEmployeeId = "Orange";
        String registeredPassword = "sillyMe";

        int maxAttempts = 3;
        int totalAttempt = 0;
        boolean loggedIn = false;

        System.out.println("CAT AGENT LOGIN ");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.println("\nEnter Cat Agent ID:");
            String employeeId = scanner.nextLine();
            System.out.println("Enter Cat Agent password:");
            String password = scanner.nextLine();
            if (employeeId.equals(registeredEmployeeId)
                    && password.equals(registeredPassword)) {
                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, our Cat Agent!");
                totalAttempt = attempt;
                loggedIn = true;
                break;
            } else {
                int remaining = maxAttempts - attempt;
                System.out.println("\nInvalid Cat Agent ID or Password.");

                if (remaining > 0) {
                    System.out.println("Attempts Remaining: " + remaining);
                }
            }

        }
        if (!loggedIn) {
            System.out.println("\nAccount Locked. Please contact support catagent@support.com.");
        }
        System.out.println("Total attempts: " + totalAttempt);
        scanner.close();
    }
}
