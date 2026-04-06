package com.example.demo.practice;

public class SafeCalculator {
    public static void main(String[] args) {

        System.out.println(calculate("10", "3", "/"));
        System.out.println(calculate("hello", "3", "+"));
        System.out.println(calculate("10", "0", "/"));
        System.out.println(calculate("10","3", "%"));

    }

    public static String calculate(String aStr, String bStr, String operator) {
        try {
            Integer a = Integer.parseInt(aStr);
            Integer b = Integer.parseInt(bStr);
            int result;
            switch (operator) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/": result = a / b; break;
                default:
                    throw new InvalidOperatorException("不支持的操作符：" + operator);

            }
            return a + " " + operator + " " + b + "=" + result;
        } catch (NumberFormatException e) {
            return "错误：输入的不是有效的整数 (" + aStr + " 或 " + bStr + ")";

        } catch (ArithmeticException e) {
            return "错误，除数不能为0";
        } catch (InvalidOperatorException e) {
            return e.getMessage();
        }

        finally {
            System.out.println("计算结束。");
        }
    }
}
