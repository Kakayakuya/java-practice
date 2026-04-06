package com.example.demo.practice;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

    ArrayList<String> fruits = new ArrayList<String>();
    fruits.add("apple");
        fruits.add("banana");
        fruits.add("lemon");
        fruits.add("orange");
        fruits.add("watermelon");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
