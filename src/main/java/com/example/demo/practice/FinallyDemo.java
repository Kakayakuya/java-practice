package com.example.demo.practice;

public class FinallyDemo {
    public static void main(String[] args) {
        System.out.println(test());

    }
    public static String test() {
        try {
            System.out.println("try块执行");
            int a = 1/0;
            return "try的返回值";
        } catch (Exception e) {
            System.out.println("catch块执行");
            return "catch的返回值";
        } finally {
            System.out.println("finally块执行");
        }
    }
}
