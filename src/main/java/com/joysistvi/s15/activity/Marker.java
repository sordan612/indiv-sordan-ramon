package com.joysistvi.s15.activity;

public class Marker extends Pen {
    private boolean permanent;

    public Marker(String brand, String color, double weightInGrams, boolean permanent) {
        super(brand, color, weightInGrams);
        this.permanent = permanent;
    }

    @Override
    public void write(){
        System.out.println("Writing boldly with a marker.");
    }

    @Override
    public void refill() {
        System.out.println("Marker: Removing the marker cap.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Marker: Writing boldly with a marker.");
    }

    @Override
    public String toString() {
        return "Type: Marker\n" +
                super.toString() + "\n" +
                "Permanent: " + (permanent ? "Yes" : "No") ;
    }

    public boolean isPermanent() {
        return permanent;
    }

    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }
}

