package com.joysistvi.s09.activity;

import java.util.Scanner;


public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of Students: ");
        int totalSizeOfStudents = scanner.nextInt();

        System.out.print("Enter the number of Subjects: ");
        int totalSizeOfSubjects = scanner.nextInt();

        scanner.nextLine();

        String[] nameOfSubjects = new String[totalSizeOfSubjects];
        String[] nameOfStudents = new String[totalSizeOfStudents];
        int[][] studentData = new int[totalSizeOfStudents][totalSizeOfSubjects];




        System.out.println("\nEnter subject names:");

        for (int i = 0; i < nameOfSubjects.length; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            nameOfSubjects[i] = scanner.nextLine();
        }




        for (int rows = 0; rows < nameOfStudents.length; rows++) {

            System.out.print("\nName of Student #" + (rows + 1) + ": ");
            nameOfStudents[rows] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");

            for (int column = 0; column < nameOfSubjects.length; column++) {

                System.out.print(nameOfSubjects[column] + ": ");
                studentData[rows][column] = scanner.nextInt();
            }

            scanner.nextLine();
        }

        System.out.println("\n========== STUDENTS GRADES ==========");

        for (int rows = 0; rows < nameOfStudents.length; rows++) {

            System.out.println("\nName of Student " + (rows + 1) + ": " + nameOfStudents[rows]);

            int totalGrade = 0;
            System.out.println("--------------");
            System.out.println("|   Grades   |");
            System.out.println("--------------");

            for (int column = 0; column < nameOfSubjects.length; column++) {

                System.out.println(nameOfSubjects[column] + ": " + studentData[rows][column]);

                totalGrade += studentData[rows][column];
            }

            double average = totalGrade * 1.0 / studentData[rows].length;

            System.out.printf("Average: %.2f%%%n", average);
        }

        scanner.close();
    }
}
