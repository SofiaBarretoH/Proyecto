package com.empresa.crudmixto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "¡Bienvenida Tatiana! 🚀 Tu proyecto con MySQL + MongoDB está corriendo.";
    }
}
