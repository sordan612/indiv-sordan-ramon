package com.joysistvi.s17.discussion;

public class Main {

    enum Role {
        TRAINEE,
        TRAINER,
        ADMIN
    }
    public static void main(String[] args) {

//        System.out.println(Role.TRAINEE);
        // AUTHENTICATION = Like login access
        // AUTHORIZATION = ROLE and Privilege access

        // Loop through an enum
        for (Role role : Role.values()) {
            System.out.println(role);
        }

//        int role = 2;
//
//        if (role == 1) {
//            System.out.println(Role.TRAINEE);
//        } else if (role == 2) {
//            System.out.println(Role.ADMIN);
//        } else if (role == 3) {
//            System.out.println(Role.TRAINER);
//        } else {
//            System.out.println("Invalid credentials");
//        }
    }
}
