package com.CafeAromaESabor.CafeAromaESabor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/")
    public String abrirLogin() {
        // Root should show the application index/home page; keep /login reserved for the login form
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
