package com.example.demo.practice;

import java.util.HashMap;
import java.util.Map;

public class FruitPriceMap {
    public static void main(String[] args) {
        HashMap<String, Integer> fruits = new HashMap<String, Integer>();

        fruits.put("lemon", 1);
        fruits.put("orange", 2);
        fruits.put("banana", 3);
        fruits.put("melon", 4);
        fruits.put("apple", 5);

        System.out.println(fruits.get("apple"));

        if (fruits.containsKey("mango")) {
            System.out.println("mango is exist.");
        } else {
            System.out.println("mango is not exist.");
        }

        int total = 0;
        for (Map.Entry<String, Integer>entry : fruits.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + "元");
            total += entry.getValue();
        }

        System.out.println(total);
    }
}
