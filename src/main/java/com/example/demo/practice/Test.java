package com.example.demo.practice;

public class Test {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.put("hello");
        stringBox.put(123);
        System.out.println(stringBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.put(123);
        System.out.println(intBox.get());
    }
}
