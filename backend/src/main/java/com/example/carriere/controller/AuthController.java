package com.example.carriere.controller;

import com.example.carriere.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired private AuthenticationManager authenticationManager;
  @Autowired private JwtUtils jwtUtils;

  @PostMapping("/login")
  public String login(@RequestBody LoginRequest request) {
    Authentication auth = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(request.username(), request.password())
    );
    return jwtUtils.generateToken(auth.getName());
  }

  record LoginRequest(String username, String password) {}
}
