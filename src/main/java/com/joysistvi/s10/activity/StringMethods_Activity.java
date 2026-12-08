package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // contains() - Determines whether a specific keyword exists in a string.
        String course = "Java Programming Fundamentals";
        boolean hasJava = course.contains("Java");
        System.out.println("Keyword Found: " + hasJava);
        // OUTPUT => Keyword Found: true


        // endsWith() - Identifies whether a string finishes with a particular extension.
        String document = "javaclass.pdf";
        boolean isPDF = document.endsWith(".pdf");
        System.out.println("PDF File: " + isPDF);
        // OUTPUT => PDF File: true


        // startsWith() - Determines whether a string begins with a particular prefix.
        String orderNumber = "ORD-2026-001";
        boolean isOrder = orderNumber.startsWith("ORD");
        System.out.println("Valid Order Prefix: " + isOrder);
        // OUTPUT => Valid Order Prefix: true


        // indexOf() - Returns the position where a character or text first appears.
        String email = "tesdastudent@gmail.com";
        int position = email.indexOf("@");
        System.out.println("Position of @: " + position);
        // OUTPUT => Position of @: 12


        // trim() - Removes unnecessary spaces surrounding a string.
        String customerName = "   Kobe Jordan    ";
        String cleanedName = customerName.trim();
        System.out.println("Customer Name: [" + cleanedName + "]");
        // OUTPUT => Customer Name: [Kobe Jordan]


        // replace() - Creates a new string with matching text replaced.
        String phoneNumber = "0917-123-4567";
        String formattedNumber = phoneNumber.replace("-", "");
        System.out.println("Phone Number: " + formattedNumber);
        // OUTPUT => Phone Number: 09171234567


        // toCharArray() - Separates a string into individual characters stored in an array.
        String code = "JAVA";
        char[] letters = code.toCharArray();
        System.out.println("First Character: " + letters[0]);
        System.out.println("Last Character: " + letters[letters.length - 1]);
        // OUTPUT:
        // First Character: J
        // Last Character: A


        // String.valueOf() - Changes a different data type into its String representation.
        double productPrice = 1299.50;
        String priceText = String.valueOf(productPrice);
        System.out.println("Product Price: " + priceText);
        // OUTPUT => Price: 1299.50

    }
}
