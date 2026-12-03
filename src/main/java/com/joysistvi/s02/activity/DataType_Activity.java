package com.joysistvi.s02.activity;

public class DataType_Activity {

    public static void main(String[] args) {
        boolean isLegendary = false;
        byte level = 100;
        short health = 540;
        int attack = 780;
        long popularity = 300_000_000000L;
        float attackSpeed = 340.59112F;
        double Defense = 667.41231241232131241312;
        char classLevel = 'S';
        String pokemonCharacter = "Pikachu";

        System.out.println("Pokemon (String) : " + pokemonCharacter);
        System.out.println("Level (byte) : " + level);
        System.out.println("Class Level (char) : " + classLevel);
        System.out.println("Legendary (boolean) : " + isLegendary);
        System.out.println("Health (short) : " + health);
        System.out.println("Attack (int) : " + attack);
        System.out.println("Attack Speed (float) : " + attackSpeed);
        System.out.println("Defense (double) : " + Defense);
        System.out.println("Popularity (long) : " + popularity);
    }
}