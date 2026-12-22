package com.dineshb.ci.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/welcome")
public class WelcomeController {

    @GetMapping("/greeting")
    public String getGreeting() {
        return "Welcome to Spring CI/CD Project";
    }
}
