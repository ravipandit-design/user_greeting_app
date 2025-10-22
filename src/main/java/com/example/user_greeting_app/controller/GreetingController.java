package com.example.user_greeting_app.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @PostMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        return "Hi, " + name;
    }
}

