package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ArrayListCars {

    public static void main(String[] args) {

        //Instantiate the arraylist
        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Lightning Mcqueen");
        cars.add("Tesla");
        cars.add("Porsche");
        cars.add("Ferrari");
        cars.set(4, "HONDA");


//        System.out.println(cars);
        Collections.sort(cars);
        cars.forEach(System.out::println);
    }
}

// CREATE
// UPDATE
// DELETE