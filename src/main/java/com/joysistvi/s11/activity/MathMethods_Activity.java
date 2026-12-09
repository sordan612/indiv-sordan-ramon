package com.joysistvi.s11.activity;

import java.util.Scanner;
public class MathMethods_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //  Math.abs()
        System.out.print("Enter a number (can be negative): ");
        double number1 = scanner.nextDouble();
        System.out.println("Math.abs(): " + Math.abs(number1));

        //  Math.max()
        System.out.print("\nEnter first number: ");
        double number2 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double number3 = scanner.nextDouble();

        System.out.println("Math.max(): " + Math.max(number2, number3));

        //  Math.min()
        System.out.print("\nEnter first number: ");
        double number4 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double number5 = scanner.nextDouble();

        System.out.println("Math.min(): " + Math.min(number4, number5));

        //  Math.sqrt()
        System.out.print("\nEnter a number to get its square root: ");
        double number6 = scanner.nextDouble();

        System.out.println("Math.sqrt(): " + Math.sqrt(number6));

        //  Math.round()
        System.out.print("\nEnter a decimal number: ");
        double number7 = scanner.nextDouble();

        System.out.println("Math.round(): " + Math.round(number7));

        //  Math.ceil()
        System.out.print("\nEnter a decimal number: ");
        double number8 = scanner.nextDouble();

        System.out.println("Math.ceil(): " + Math.ceil(number8));

        //  Math.floor()
        System.out.print("\nEnter a decimal number: ");
        double number9 = scanner.nextDouble();

        System.out.println("Math.floor(): " + Math.floor(number9));

        //  Math.random()
        double randomNumber = Math.random();
        System.out.println("\nMath.random(): " + randomNumber);

        //  Math.exp()
        System.out.print("\nEnter a number for the exponent of e: ");
        double number10 = scanner.nextDouble();

        System.out.println("Math.exp(): " + Math.exp(number10));


        //  Math.pow() -  Raises a number to a power.
        System.out.print("\nEnter the base number: ");
        double base = scanner.nextDouble();
        System.out.print("Enter the exponent: ");
        double exponent = scanner.nextDouble();
        // System.out.println("4. Math.pow(2, 3) = " + Math.pow(2, 3));
        //
        // Example #1:  2^3 = 2 x 2 x 2
        //
        //   First multiplication
        //      2 × 2 = 4
        //
        //   Second multiplication
        //      4 × 2 = 8
        //
        //   Final answer
        //         8
        //  Output: 8.0
        //
        //
        //  Example #2: 5^4 = 5 x 5

        //   First multiplication
        //      5 × 5 = 25
        //
        //   Second multiplication
        //      25 × 5 = 125
        //
        //   Third multiplication
        //      125 × 5 = 625
        //
        //   Output: 625
        //
        scanner.close();
    }
}
