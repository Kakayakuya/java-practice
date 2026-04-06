package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class HelloController {
//    @GetMapping("/hello")
//    public String hello() {
//        return "Hello World";
//    }
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "World") String name) {
        return "Hello " + name;
    }

    @GetMapping("/add")
    public String add(@RequestParam int a, @RequestParam int b) {
        int result = a + b;
        return a + " + " + b + " = " + result;
    }

    @GetMapping("/multiply")
    public String multiply(@RequestParam int a, @RequestParam int b) {
        int result = a * b;
        return a + " * " + b + " = " + result;
    }

    @GetMapping("/calculate")
    public String calculate(@RequestParam int a, @RequestParam int b, @RequestParam String operator) {
        if (Objects.equals(operator, "+")) {
            int result = a + b;
            return a + " + " + b + " = " + result;
        } else if (Objects.equals(operator, "-")) {
            int result = a - b;
            return a + " - " + b + " = " + result;
        } else if (Objects.equals(operator, "*")) {
            int result = a * b;
            return a + " * " + b + " = " + result;
        } else if (Objects.equals(operator, "/")){
            if (b == 0) {
                return "除数不能为0";
            } else {
                int result = a / b;
                return a + " / " + b + " = " + result;
            }
        } else {
            return "不支持的运算";
        }
    }
}
