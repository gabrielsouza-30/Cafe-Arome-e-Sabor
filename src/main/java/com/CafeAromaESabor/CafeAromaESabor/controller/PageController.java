package com.CafeAromaESabor.CafeAromaESabor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class PageController {
    @GetMapping("/paginas/login.html")
    public String login() {
        return "paginas/login"; // Retorna o arquivo localizado em templates/paginas/login.html
    }

    @GetMapping("/index.html")
    public String index() {
        return "index"; // Retorna o arquivo localizado em templates/index.html
    }
}
