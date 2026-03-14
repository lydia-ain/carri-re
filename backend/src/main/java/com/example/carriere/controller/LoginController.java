package com.example.carriere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:5500") // ton front
@Controller

public class LoginController {

  @GetMapping("/login")
  public String login() {
    return "login"; // retourne src/main/resources/templates/login.html
  }

  @GetMapping("/dashboard")
  public String dashboard() {
    return "dashboard"; // page après connexion
  }
}
