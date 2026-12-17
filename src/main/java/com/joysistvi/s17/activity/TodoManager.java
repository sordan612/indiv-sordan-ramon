package com.joysistvi.s17.activity;

import java.util.Scanner;
import java.util.ArrayList;

public class TodoManager {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();
    static boolean running = true;

    public static void main(String[] args) {
        showMenu();
    }


    static void showMenu() {
        System.out.println("--- Todo Manager Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");

        int userInput = getInput("Enter a choice: ");

        switch (userInput) {
            case 1 -> addTask();
            case 2 -> viewTasks();
            case 3 -> updateTask();
            case 4 -> removeTask();
            case 5 -> clearTasks();
            case 0 -> {
                System.out.println("Exiting TodoManager. Goodbye!");
                running = false;
            }
            default -> {
                System.out.println("Invalid choice. Please try again.");
                showMenu();
                return;}

        }
    }


    static void addTask() {
        System.out.print("Enter task: ");
        String newlyAddedTask = scanner.nextLine();
        tasks.add(newlyAddedTask);
        System.out.println("Task added.");
        System.out.println();
        showMenu();

    }

    static void viewTasks() {
        int numbering = 0;
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
        } else {
            for (String task: tasks) {
                numbering++;
                System.out.println(numbering + ". " + task);
            }
        }
        System.out.println();
        showMenu();
    }

    static void updateTask() {
        if (tasks.size() == 0) {
            System.out.println("No tasks yet.");
            showMenu();
        } else {
            int userInputInUpdate = getInput("Enter a task number: ");
            userInputInUpdate--;


            System.out.println("Enter new task: ");
            String userNewUpdate = scanner.nextLine();
            tasks.set(userInputInUpdate, userNewUpdate);
            System.out.println( "Task #" + (userInputInUpdate + 1) + " successfully updated.\n");
            showMenu();
        }


    }

    static void removeTask() {
        if (tasks.size() == 0) {
            System.out.println("No tasks yet.");
            showMenu();
        } else {
            int userInputInUpdate = getInput("Enter a task number: ");
            userInputInUpdate--;
            tasks.remove(userInputInUpdate);
            System.out.println("Task #" + userInputInUpdate + " has been removed from the list.\n");
            showMenu();
        }

    }

    static void clearTasks() {
        tasks.clear();
        System.out.println("Successfully remove all tasks from the list.\n");
        showMenu();
    }


    public static int getInput(String prompt) {
        while (running) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please try again.");
            } catch (IndexOutOfBoundsException d) {
                System.out.println("Invalid task number.");
            }
        }
        return 100;
    }
}


