package com.example.demo.practice;

public class ColorCircle extends AbstractShape{
    private double radius;

    public ColorCircle (double radius, String color) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return (radius * radius * Math.PI);
    }

    @Override
    public double perimeter() {
        return (2 * Math.PI * radius);
    }

    public static void main(String[] args) {
        AbstractShape abstractShape = new ColorCircle(2.2, "red");
        System.out.println("面积：" + abstractShape.area());
        System.out.println("周长：" + abstractShape.perimeter());
    }
}
