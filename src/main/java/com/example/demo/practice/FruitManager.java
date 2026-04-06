package com.example.demo.practice;

import java.util.ArrayList;

public class FruitManager {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<String>();

        // add five fruits
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("lemon");
        fruits.add("grape");
        fruits.add("orange");

        System.out.println(fruits.size());

        if (fruits.contains("grape")) {
            System.out.println(fruits);
        } else {
            System.out.println("don't have grape.");
        }

        String removedFruit = fruits.remove(1);
        System.out.println(removedFruit);

        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("第" + (i+1)  + "个: " + fruits.get(i));
        }




    }
}
