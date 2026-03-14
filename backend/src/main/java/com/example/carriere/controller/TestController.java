package com.example.carriere.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")  // l'URL racine
    public String home() {
        return "HelllAZETYs123456o  lydia Spring Boot!";
    }
}
