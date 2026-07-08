package com.example.jwtsecurity.controller;

import com.example.jwtsecurity.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String username) {

        String token = jwtUtil.generateToken(username);

        return Map.of("token", token);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello secured API";
    }
}