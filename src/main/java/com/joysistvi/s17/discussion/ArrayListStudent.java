package com.joysistvi.s17.discussion;
import java.util.ArrayList;
import java.util.List;
public class ArrayListStudent {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(20,"Ponkey Cat","BSIT",4));
        students.add(new Student(21,"Pumpkin Cat","BSCPE",3));
        students.add(new Student(22,"Orange Cat","BSCS",3));

       students.forEach(System.out::println);
    }
}
