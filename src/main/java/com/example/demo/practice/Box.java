package com.example.demo.practice;

public class Box<T> {
    private T content;

    public void put(T item) {
        content = item;
    }

    public T get() {
        return content;
    }
}
