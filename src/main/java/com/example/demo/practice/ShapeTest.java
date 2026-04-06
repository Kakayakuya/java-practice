package com.example.demo.practice;

public class ShapeTest {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(1.1, 2.2);
        Circle circle = new Circle(2.2);

        System.out.println(rectangle.area());
        System.out.println(circle.area());
        System.out.println(rectangle.perimeter());
        System.out.println(circle.perimeter());

        Shape[] shapes = {new Circle(2.2), new Rectangle(1.1, 2.2)};
        for (Shape shape : shapes) {
            System.out.println("面积：" + shape.area());
            System.out.println("周长：" + shape.perimeter());
        }

    }
}
