package com.joysistvi.s18.discussion;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetColor {

    public static void main(String[] args) {
        Set<String> colors = new HashSet<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");
        colors.add("Red");
        colors.add("Black");
        colors.add("Black");
//        System.out.println(colors);

//        for (String color : colors) {
//            System.out.println(colors);
//        }

//        colors.forEach(System.out::println);

        //Get the iterator from the collection
        Iterator<String> color = colors.iterator();

        // Loop while there is still next time
        while (color.hasNext()) {
            String currentColor = color.next();
            System.out.println(currentColor);
        }
//        if (colors.contains("Black")){
//            System.out.println("Set has a color Black!");
//        } else {
//            System.out.println("No color Black!");
//        }


    }
}
