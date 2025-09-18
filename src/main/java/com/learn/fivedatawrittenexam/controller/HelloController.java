package com.learn.fivedatawrittenexam.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello_world")
public class HelloController {
    @GetMapping
    public String helloWorld() {
        return "Hello World";
    }
}
