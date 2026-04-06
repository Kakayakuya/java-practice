package com.example.demo.practice;

import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};
        HashMap<String, Integer> fruits = new HashMap<String, Integer>();

            for (int i = 0; i < words.length; i++) {
                if (fruits.containsKey(words[i])) {
                    fruits.put(words[i], fruits.get(words[i]) + 1);
                } else {
                    fruits.put(words[i], 1);
                }

            }
            int max  = 0;
            String maxWord  = "";
            for (Map.Entry<String, Integer>entry : fruits.entrySet()) {
                if (max < entry.getValue()) {
                    max = entry.getValue();
                    maxWord = entry.getKey();
                }
                System.out.println(entry.getKey() + ": " + entry.getValue() + "次");
            }
        System.out.println(maxWord + ": " + max + "次");
    }
}
