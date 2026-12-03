package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {
        // If the person is allowed to enter in the event.
        int age = 17;
        boolean hasValidID = true;

        // If there are no classes today.
        boolean isWeekend = true;
        boolean isHoliday = false;

        // Evaluate the student's grade
        int score = 89;

        // Evaluate the student's grade
        int num = 54, num2 =87;


        System.out.println("Allowed to enter event : " + (age >= 18 && hasValidID == true));
        System.out.println("No classes today       : " + (isWeekend || isHoliday));
        System.out.println("Exam Result            : " + (score >= 75 ?"Passed":"Failed"));
        System.out.println("Large Number           : " + (num > num2 ? num : num2));
    }
}
