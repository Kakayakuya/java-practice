package com.example.demo.practice;

public class ExceptionDemo {
    public static void main(String[] args) {
        String[] fruits = {"apple", "banana", "orange"};
        try {
            System.out.println(fruits[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("索引越界了：" + e.getMessage());}
        System.out.println("程序继续执行");
    }

}