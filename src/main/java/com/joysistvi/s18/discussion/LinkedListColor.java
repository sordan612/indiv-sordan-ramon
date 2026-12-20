package com.joysistvi.s18.discussion;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListColor {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");
        colors.add("Red");

        colors.addFirst("Black");
        colors.addLast("Black");
        colors.removeLast();
        colors.removeFirst();
        String firstColor = colors.getFirst();
        String lastColor = colors.getLast();

        // Before evolving
        colors.forEach((color -> System.out.println(color)));
        // Now it is Short coded
        colors.forEach(System.out::println);

//        System.out.println(firstColor);
//        System.out.println(lastColor);
    }
}
