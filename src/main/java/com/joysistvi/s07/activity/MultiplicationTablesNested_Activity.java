package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++){
            System.out.println();
            System.out.println("Multiplication Table of " + i);
            for (int num = 1; num <= 10; num++) {
                System.out.println(i + " x " + num + " = " + (i * num));
            }
        }
    }
}