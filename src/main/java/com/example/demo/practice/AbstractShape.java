package com.example.demo.practice;

public abstract class AbstractShape {
    private String color;

    public AbstractShape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double area();
    public abstract double perimeter();
}
