package com.example.jwtsecurity.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String home() {
        return "✔ Secure Endpoint Access Granted";
    }
}