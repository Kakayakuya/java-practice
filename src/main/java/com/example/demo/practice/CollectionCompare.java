package com.example.demo.practice;

import java.util.HashSet;

public class CollectionCompare {
    public static void main(String[] args) {
        String[] arr1 = {"apple", "banana", "orange", "grape"};
        String[] arr2 = {"banana", "grape", "mango", "kiwi"};

        HashSet<String> union = new HashSet<String>();
        HashSet<String> intersection = new HashSet<String>();
        HashSet<String> difference = new HashSet<String>();

        for (int i = 0; i < arr2.length; i++) {
            union.add(arr2[i]);
        }

        for (int i = 0; i < arr1.length; i++) {
            if (union.contains(arr1[i])){
                intersection.add(arr1[i]);
            } else {
                difference.add(arr1[i]);
            }
        }
        for (int i = 0; i < arr1.length; i++) {
            union.add(arr1[i]);

        }

        System.out.println(union);
        System.out.println(intersection);
        System.out.println(difference);
    }
}
