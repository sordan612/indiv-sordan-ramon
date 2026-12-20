package com.joysistvi.s18.discussion;

import java.util.HashMap;
import java.util.Map;

public class HashMapPriceList {

    public static void main(String[] args) {
        Map<String, Double> priceList = new HashMap<>();
        priceList.put("Coffee", 120.00);
        priceList.put("Sandwich", 85.50);
        priceList.put("Bottle Water", 25.00);

//        System.out.println(priceList.get("Bottle Water"));
//
//        System.out.println(priceList.containsKey("Coffee"));
//        System.out.println(priceList.containsValue(120.00));

        for (String item : priceList.keySet()){
            System.out.println("Key Product: " + item);
        }

        for (Double item : priceList.values()){
            System.out.println("Double Product: " + item);
        }

        // Before evolving
        priceList.forEach((item, price)-> {
            System.out.println(item + " : " + price);
        });
        // Now it is Short coded
        priceList.forEach((item, price)-> System.out.println(item + " : " + price));
    }
}
