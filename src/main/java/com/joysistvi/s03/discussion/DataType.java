package com.joysistvi.s03.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'M';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_000000L;
        float price = 10.59112F;
        double price2 = 69.41231241232131241312;
        String firstName = "Ramon";
        String lastName = "Sordan";

        // Expected Output: Sordan, Ramon M.
        System.out.println(lastName + ", " + firstName + " " + middleInitial + ".");

        // concatenation(+) -> is the process of joining two or more strings together
    }
}