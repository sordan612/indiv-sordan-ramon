package com.joysistvi.s13.discussion;

public class Main {
    public static void main(String[] args) {
        Ballpen ballpen = new Ballpen();
        ballpen.setBrand("Titus");
        ballpen.setColor("Blue");
        ballpen.setPointSize(0.7);
        ballpen.setWeightInGrams(7.6);

        System.out.println("Ballpen Information Program");
        System.out.println("Brand: " + ballpen.getBrand());
        System.out.println("Color: " + ballpen.getColor());
        System.out.println("PointSize: " + ballpen.getPointSize());
        System.out.println("WeightInGrams: " + ballpen.getWeightInGrams());
    }

}
